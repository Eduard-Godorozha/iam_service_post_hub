package com.eduard.iam_service_post_hub.service.impl;

import com.eduard.iam_service_post_hub.mapper.UserMapper;
import com.eduard.iam_service_post_hub.model.constants.ApiErrorMessage;
import com.eduard.iam_service_post_hub.model.dto.user.UserDTO;
import com.eduard.iam_service_post_hub.model.entity.User;
import com.eduard.iam_service_post_hub.model.exception.DataExistException;
import com.eduard.iam_service_post_hub.model.exception.NotFoundException;
import com.eduard.iam_service_post_hub.model.request.user.NewUserRequest;
import com.eduard.iam_service_post_hub.model.response.IamResponse;
import com.eduard.iam_service_post_hub.repository.UserRepository;
import com.eduard.iam_service_post_hub.service.UserService;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public IamResponse<UserDTO> getById(@NotNull Long userId) {
        User user =  userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException(ApiErrorMessage.USER_NOT_FOUND_BY_ID.getMessage(userId)));
        UserDTO userDTO = userMapper.toDto(user);
        return IamResponse.success(userDTO);
    }

    @Override
    public IamResponse<UserDTO> createUser(@NotNull NewUserRequest newUserRequest) {
        if (userRepository.existsByUsername(newUserRequest.getUsername())) {
            throw new DataExistException(ApiErrorMessage.USERNAME_ALREADY_EXIST.getMessage(newUserRequest.getUsername()));
        }
        if (userRepository.existsByEmail(newUserRequest.getEmail())) {
            throw new DataExistException(ApiErrorMessage.EMAIL_ALREADY_EXIST.getMessage(newUserRequest.getEmail()));
        }

        User user = userMapper.createUser(newUserRequest);
        User savedUser =  userRepository.save(user);
        UserDTO userDTO = userMapper.toDto(savedUser);

        return IamResponse.success(userDTO);
    }
}
