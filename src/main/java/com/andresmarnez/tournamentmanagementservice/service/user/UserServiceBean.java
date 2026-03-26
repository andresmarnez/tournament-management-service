package com.andresmarnez.tournamentmanagementservice.service.user;

import com.andresmarnez.tournamentmanagementservice.exception.service.NotFoundServiceException;
import com.andresmarnez.tournamentmanagementservice.model.UserEntity;
import com.andresmarnez.tournamentmanagementservice.repository.UserRepository;
import com.andresmarnez.tournamentmanagementserviceapi.requests.user.UpdateUserRequest;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
public class UserServiceBean implements UserService {

    private final UserRepository userRepository;

    @Inject
    public UserServiceBean(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public List<UserEntity> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public UserEntity getUserById(UUID id) {
        return userRepository.findById(id.toString())
                .orElseThrow(() -> new NotFoundServiceException("User not found: " + id));
    }

    @Override
    @Transactional
    public UserEntity updateUser(UUID id, UpdateUserRequest request) {
        UserEntity user = getUserById(id);
        if (request.getDisplayName() != null) {
            user.displayName = request.getDisplayName();
        }
        if (request.getEmail() != null) {
            user.email = request.getEmail();
        }
        return userRepository.save(user);
    }

    @Override
    @Transactional
    public void deleteUser(UUID id) {
        UserEntity user = getUserById(id);
        userRepository.delete(user);
    }
}
