package com.example.gatewayAPI.controller;

import com.example.gatewayAPI.model.dto.UserRequestDTO;
import com.example.gatewayAPI.model.dto.UserResponseDTO;
import com.example.gatewayAPI.service.MailProducerService;
import com.example.gatewayAPI.service.UserProducerService;
import com.fasterxml.jackson.core.JsonProcessingException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import javax.validation.Valid;
import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class GatewayController {

    private final UserProducerService userProducerService;
    private final MailProducerService mailProducerService;

    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody @Valid UserRequestDTO userDTO) throws JsonProcessingException {
        ResponseEntity<?> responseEntity = userProducerService.createUser(userDTO);
        mailProducerService.sendMassageCreateUser(userDTO.getEmail());
        return responseEntity;
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getUsersById(@PathVariable int id) throws JsonProcessingException {
        return ResponseEntity.ok(userProducerService.getUserById(id));
    }

    @GetMapping
    public ResponseEntity<?> getAllUsers() {
        return ResponseEntity.ok(userProducerService.getAllUsers());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(@PathVariable int id, @RequestBody @Valid UserRequestDTO userDTO) throws JsonProcessingException {
        return userProducerService.updateUser(id, userDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUserByID(@PathVariable int id) throws JsonProcessingException {
        String email = ((UserResponseDTO) Objects.requireNonNull(userProducerService.getUserById(id).getBody())).getEmail();
        ResponseEntity<?> responseEntity = userProducerService.deleteUserById(id);
        mailProducerService.sendMassageDeleteUser(email);
        return responseEntity;
    }

    @DeleteMapping
    public ResponseEntity<?> deleteAllUsers() {
        List<UserResponseDTO> userList;
        userList = (List<UserResponseDTO>) userProducerService.getAllUsers().getBody();
        ResponseEntity<?> responseEntity = userProducerService.deleteAllUsers();
        for (UserResponseDTO userResponseDTO : userList) {
            mailProducerService.sendMassageDeleteUser(userResponseDTO.getEmail());
        }
        return responseEntity;
    }
}
