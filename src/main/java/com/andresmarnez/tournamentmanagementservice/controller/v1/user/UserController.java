package com.andresmarnez.tournamentmanagementservice.controller.v1.user;

import com.andresmarnez.tournamentmanagementservice.exception.service.NotFoundServiceException;
import com.andresmarnez.tournamentmanagementservice.mappers.UserMapper;
import com.andresmarnez.tournamentmanagementservice.service.user.UserService;
import com.andresmarnez.tournamentmanagementserviceapi.contract.UserResource;
import com.andresmarnez.tournamentmanagementserviceapi.exception.ErrorType;
import com.andresmarnez.tournamentmanagementserviceapi.exception.UserResourceException;
import com.andresmarnez.tournamentmanagementserviceapi.model.user.User;
import com.andresmarnez.tournamentmanagementserviceapi.requests.user.UpdateUserRequest;
import jakarta.inject.Inject;
import jakarta.ws.rs.Path;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.UUID;

@Controller
@Path("/users")
public class UserController implements UserResource {

    private final UserService userService;
    private final UserMapper userMapper;

    @Inject
    public UserController(UserService userService, UserMapper userMapper) {
        this.userService = userService;
        this.userMapper = userMapper;
    }

    @Override
    public List<User> getAllUsers() throws UserResourceException {
        try {
            return userMapper.entityToApi(userService.getAllUsers());
        } catch (Exception e) {
            throw new UserResourceException(e, ErrorType.INTERNAL_ERROR);
        }
    }

    @Override
    public User getUserById(UUID id) throws UserResourceException {
        try {
            return userMapper.entityToApi(userService.getUserById(id));
        } catch (NotFoundServiceException e) {
            throw new UserResourceException(e, ErrorType.VALIDATION_ERROR);
        } catch (Exception e) {
            throw new UserResourceException(e, ErrorType.INTERNAL_ERROR);
        }
    }

    @Override
    public User updateUser(UUID id, UpdateUserRequest request) throws UserResourceException {
        try {
            return userMapper.entityToApi(userService.updateUser(id, request));
        } catch (NotFoundServiceException e) {
            throw new UserResourceException(e, ErrorType.VALIDATION_ERROR);
        } catch (Exception e) {
            throw new UserResourceException(e, ErrorType.INTERNAL_ERROR);
        }
    }

    @Override
    public void deleteUser(UUID id) throws UserResourceException {
        try {
            userService.deleteUser(id);
        } catch (NotFoundServiceException e) {
            throw new UserResourceException(e, ErrorType.VALIDATION_ERROR);
        } catch (Exception e) {
            throw new UserResourceException(e, ErrorType.INTERNAL_ERROR);
        }
    }
}
