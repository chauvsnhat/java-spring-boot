package com.whisper.shop_app.services;

import com.whisper.shop_app.dtos.UserDTO;
import com.whisper.shop_app.models.User;

public interface IUserService {
    User createUser(UserDTO userDTO) throws Exception;
    String login(String phoneNumber, String password) throws Exception;
}