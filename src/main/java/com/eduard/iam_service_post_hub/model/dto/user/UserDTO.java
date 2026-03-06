package com.eduard.iam_service_post_hub.model.dto.user;

import com.eduard.iam_service_post_hub.model.enums.RegistrationStatus;

import java.time.LocalDateTime;

public record UserDTO(
        Long id,
        String username,
        String email,
        LocalDateTime created,
        LocalDateTime lastLogin,
        RegistrationStatus registrationStatus) {}
