package com.andresmarnez.tournamentmanagementservice.service.user;

import com.andresmarnez.tournamentmanagementservice.model.UserEntity;
import com.andresmarnez.tournamentmanagementserviceapi.requests.user.UpdateUserRequest;

import java.util.List;
import java.util.UUID;

public interface UserService {

    List<UserEntity> getAllUsers();

    UserEntity getUserById(UUID id);

    UserEntity updateUser(UUID id, UpdateUserRequest request);

    void deleteUser(UUID id);
}
