package com.eduard.iam_service_post_hub.model.dto.post;

import java.time.LocalDateTime;

public record PostSearchDTO(
        Long id,
        String title,
        String content,
        Integer likes,
        LocalDateTime created,
        Boolean isDeleted
) {}
