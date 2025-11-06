package com.example.userServise.service;

import com.example.userServise.exception.NotFoundException;
import com.example.userServise.mapper.UserMapper;
import com.example.userServise.model.dto.UserRequestDTO;
import com.example.userServise.model.dto.UserResponseDTO;
import com.example.userServise.model.entity.User;
import com.example.userServise.repository.UserRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final ObjectMapper objectMapper;

    public UserResponseDTO createUser(String payload) throws JsonProcessingException {
        UserRequestDTO userCreateDTO = objectMapper.readValue(payload, UserRequestDTO.class);
        User user = userMapper.toUser(userCreateDTO);
        User savedUser = userRepository.save(user);
        return userMapper.toResponseDTO(savedUser);
    }

    public UserResponseDTO getUserById(String payload) throws JsonProcessingException {
        Integer id = objectMapper.readValue(payload, Integer.class);
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Not found user id = ".concat(String.valueOf(id))));
        return userMapper.toResponseDTO(user);
    }

    public List<UserResponseDTO> getAllUsers() {
        return userMapper.toResponseDTOList(userRepository.findAll());
    }

    public UserResponseDTO updateUser(String payload) throws JsonProcessingException {
        JsonNode root = objectMapper.readTree(payload);
        int id = objectMapper.treeToValue(root.get("id"), Integer.class);
        UserRequestDTO userRequestDTO = objectMapper.treeToValue(root.get("userRequestDTO"), UserRequestDTO.class);

        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Not found user id = ".concat(String.valueOf(id))));
        userMapper.updateEntityFromDTO(userRequestDTO, user);
        User updatedUser = userRepository.save(user);
        return userMapper.toResponseDTO(updatedUser);
    }

    public UserResponseDTO deleteUserById(String payload) throws JsonProcessingException {
        Integer id = objectMapper.readValue(payload, Integer.class);
        if (!userRepository.existsById(id)) {
            throw new NotFoundException("Not found user id = ".concat(String.valueOf(id)));
        }
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Not found user id = ".concat(String.valueOf(id))));
        userRepository.deleteById(id);
        return userMapper.toResponseDTO(user);
    }

    public ResponseEntity<?> deleteAllUsers() {
        userRepository.deleteAll();
        return new ResponseEntity<>(HttpStatus.OK);
    }
}