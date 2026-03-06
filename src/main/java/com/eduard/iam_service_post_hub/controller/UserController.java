package com.eduard.iam_service_post_hub.controller;

import com.eduard.iam_service_post_hub.model.constants.ApiLogMessage;
import com.eduard.iam_service_post_hub.model.dto.user.UserDTO;
import com.eduard.iam_service_post_hub.model.request.user.NewUserRequest;
import com.eduard.iam_service_post_hub.model.response.IamResponse;
import com.eduard.iam_service_post_hub.service.UserService;
import com.eduard.iam_service_post_hub.utils.ApiUtils;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@Validated
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    @GetMapping("/{id}")
    public ResponseEntity<IamResponse<UserDTO>> getUserById(
            @PathVariable(name = "id") Long id) {
        log.trace(ApiLogMessage.NAME_OF_CURRENT_METHOD.toString(), ApiUtils.getMethodName());

        IamResponse<UserDTO> response = userService.getById(id);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/create")
    public ResponseEntity<IamResponse<UserDTO>> createUser(
            @RequestBody @Valid NewUserRequest request){
        log.trace(ApiLogMessage.NAME_OF_CURRENT_METHOD.toString(), ApiUtils.getMethodName());
        IamResponse<UserDTO> response = userService.createUser(request);
        return ResponseEntity.ok(response);
    }
}
