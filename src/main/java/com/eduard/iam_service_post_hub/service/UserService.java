package com.eduard.iam_service_post_hub.service;

import com.eduard.iam_service_post_hub.model.dto.user.UserDTO;
import com.eduard.iam_service_post_hub.model.request.user.NewUserRequest;
import com.eduard.iam_service_post_hub.model.response.IamResponse;
import jakarta.validation.constraints.NotNull;

public interface UserService {

    IamResponse<UserDTO> getById(@NotNull Long userId);

    IamResponse<UserDTO> createUser(@NotNull NewUserRequest  newUserRequest);
}
