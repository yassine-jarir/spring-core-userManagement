package com.userManagement.services;

import com.userManagement.dto.UserRequestDTO;
import com.userManagement.dto.UserResponseDTO;
import com.userManagement.model.User;
import com.userManagement.mapper.UserMapper;
import com.userManagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class UserService {

    @Autowired
    private UserRepository repo;

    @Autowired
    private UserMapper userMapper;

    public List<UserResponseDTO> findAll() {
        return repo.findAll()
                .stream()
                .map(userMapper::toDTO)
                .collect(Collectors.toList());
    }

    public UserResponseDTO findById(Long id) {
        User user = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return userMapper.toDTO(user);
    }

    public UserResponseDTO save(UserRequestDTO userRequest) {
        if (repo.existsByEmail(userRequest.getEmail())) {
            throw new RuntimeException( userRequest.getEmail() + "email ready in use");
        }

        User user = userMapper.toEntity(userRequest);
        User savedUser = repo.save(user);
        return userMapper.toDTO(savedUser);
    }

    public UserResponseDTO update(Long id, UserRequestDTO userReq) {
        User userFromDB = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (repo.existsByEmail(userReq.getEmail())) {
            throw new RuntimeException("Email already used.");
        }

        userMapper.updateEntity(userReq, userFromDB);
        User updatedUser = repo.save(userFromDB);
        return userMapper.toDTO(updatedUser);
    }

    public void delete(Long id) {
        User user = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        repo.delete(user);

    }
}