package com.eduard.iam_service_post_hub.service;

import com.eduard.iam_service_post_hub.model.dto.post.PostDTO;
import com.eduard.iam_service_post_hub.model.dto.post.PostSearchDTO;
import com.eduard.iam_service_post_hub.model.request.post.PostRequest;
import com.eduard.iam_service_post_hub.model.request.post.PostSearchRequest;
import com.eduard.iam_service_post_hub.model.request.post.UpdatePostRequest;
import com.eduard.iam_service_post_hub.model.response.IamResponse;
import com.eduard.iam_service_post_hub.model.response.PaginationResponse;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.domain.Pageable;

public interface PostService {
    IamResponse<PostDTO> getById(@NotNull Long id);

    IamResponse<PostDTO> createPost(@NotNull PostRequest postRequest);

    IamResponse<PostDTO> updatePost(@NotNull Long id, @NotNull UpdatePostRequest updatePostRequest);

    void softDeletePost(@NotNull Long id);

    IamResponse<PaginationResponse<PostSearchDTO>> findAllPosts(Pageable pageable);

    IamResponse<PaginationResponse<PostSearchDTO>> searchPosts(@NotNull PostSearchRequest request, Pageable pageable);
}
