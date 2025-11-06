package com.example.userServise.mapper;

import com.example.userServise.model.dto.UserRequestDTO;
import com.example.userServise.model.dto.UserResponseDTO;
import com.example.userServise.model.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "name", source = "userRequestDTO.userName")
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    User toUser(UserRequestDTO userRequestDTO);

    @Mapping(target = "userName", source = "name")
    UserResponseDTO toResponseDTO(User user);

    @Mapping(target = "name", source = "userRequestDTO.userName")
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    User updateEntityFromDTO(UserRequestDTO userRequestDTO, @MappingTarget User user);

    List<UserResponseDTO> toResponseDTOList(List<User> users);
}
