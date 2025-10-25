package com.userManagement.mapper;

import com.userManagement.dto.UserRequestDTO;
import com.userManagement.dto.UserResponseDTO;
import com.userManagement.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User toEntity(UserRequestDTO dto) {
        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        return user;
    }

    public UserResponseDTO toDTO(User user) {
        return new UserResponseDTO(
                user.getId(),
                user.getName(),
                user.getEmail()
        );
    }

    public void updateEntity(UserRequestDTO newUserDTO, User userFromDB) {
        userFromDB.setName(newUserDTO.getName());
        userFromDB.setEmail(newUserDTO.getEmail());
        userFromDB.setPassword(newUserDTO.getPassword());
    }
}