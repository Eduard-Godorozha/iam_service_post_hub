package com.eduard.iam_service_post_hub.model.dto.post;

import java.time.LocalDateTime;

public record PostDTO(
        Long id,
        String title,
        String content,
        Integer likes,
        LocalDateTime created
) {}
