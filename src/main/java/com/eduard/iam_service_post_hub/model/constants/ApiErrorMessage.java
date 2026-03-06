package com.eduard.iam_service_post_hub.model.constants;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum ApiErrorMessage {
    POST_NOT_FOUND_BY_ID("Post with ID: %s was not found"),
    POST_ALREADY_EXISTS("Post with Title: %s already exists"),
    USER_NOT_FOUND_BY_ID("User with ID: %s was not found"),
    USERNAME_ALREADY_EXIST("Username: %s already exists"),
    EMAIL_ALREADY_EXIST("Email: %s already exists")
    ;
    private final String message;

    public String getMessage(Object... args) {
        return String.format(message, args);
    }

}
