package com.PEWUE;

import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserDto toDto(User user);

    User toEntity(UserCreateCommand command);

    User toPojo(UserEntity entity);

    UserEntity toEntity(User pojo);
}
