package com.eduard.iam_service_post_hub.model.request.post;

import com.eduard.iam_service_post_hub.model.enums.PostSortField;
import lombok.Data;

@Data
public class PostSearchRequest {

    private String title;
    private String content;
    private Integer likes;


    private Boolean deleted;
    private String keyword;
    private PostSortField sortField;
}
