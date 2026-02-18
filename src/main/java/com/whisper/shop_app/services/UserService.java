package com.whisper.shop_app.services;

import com.whisper.shop_app.dtos.UserDTO;
import com.whisper.shop_app.models.*;
import com.whisper.shop_app.repositories.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService implements IUserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    @Override
    public User createUser(UserDTO userDTO) throws Exception {
        // Kiểm tra số điện thoại đã tồn tại chưa
        if(userRepository.existsByPhoneNumber(userDTO.getPhoneNumber())) {
            throw new Exception("Số điện thoại đã tồn tại");
        }
        Role role = roleRepository.findById(userDTO.getRoleId())
                .orElseThrow(() -> new Exception("Không tìm thấy quyền hạn"));

        // Kiểm tra nếu là ADMIN thì không cho đăng ký (chặn ở đây cho an toàn)
        if(role.getName().toUpperCase().equals(Role.ADMIN)) {
            throw new Exception("Bạn không thể đăng ký tài khoản Admin");
        }

        // Convert DTO -> Entity
        User newUser = User.builder()
                .fullName(userDTO.getFullName())
                .phoneNumber(userDTO.getPhoneNumber())
                .password(userDTO.getPassword()) // Tạm thời lưu password chưa mã hóa
                .address(userDTO.getAddress())
                .dateOfBirth(userDTO.getDateOfBirth())
                .facebookAccountId(userDTO.getFacebookAccountId())
                .googleAccountId(userDTO.getGoogleAccountId())
                .active(true)
                .role(role)
                .build();

        return userRepository.save(newUser);
    }

    @Override
    public String login(String phoneNumber, String password) throws Exception {
        User user = userRepository.findByPhoneNumber(phoneNumber)
                .orElseThrow(() -> new Exception("Sai số điện thoại hoặc mật khẩu"));

        // So sánh mật khẩu (Tạm thời so sánh thường, sau này dùng BCrypt)
        if(!user.getPassword().equals(password)) {
            throw new Exception("Sai số điện thoại hoặc mật khẩu");
        }

        // Trả về token (Sau này sẽ trả về JWT Token ở đây)
        return "JWT_TOKEN_SE_O_DAY";
    }
}