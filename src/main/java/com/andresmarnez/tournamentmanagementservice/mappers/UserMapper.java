package com.andresmarnez.tournamentmanagementservice.mappers;

import com.andresmarnez.tournamentmanagementservice.model.UserEntity;
import com.andresmarnez.tournamentmanagementserviceapi.model.user.User;
import com.andresmarnez.tournamentmanagementserviceapi.model.user.UserId;
import com.andresmarnez.tournamentmanagementserviceapi.model.user.Role;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
import java.util.UUID;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "userId.uuid", source = "uuid")
    @Mapping(target = "role", expression = "java(mapRole(entity.role))")
    User entityToApi(UserEntity entity);

    List<User> entityToApi(List<UserEntity> entities);

    default UserId mapUserId(String uuid) {
        return new UserId(UUID.fromString(uuid));
    }

    default Role mapRole(String role) {
        return Role.valueOf(role);
    }
}
