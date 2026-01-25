package org.pet.bookms.mapper;

import org.mapstruct.Mapper;
import org.pet.bookms.database.entity.User;
import org.pet.bookms.dto.UserResponseDto;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserResponseDto toDto(User user);

    List<UserResponseDto> toDtoList(List<User> users);
}
