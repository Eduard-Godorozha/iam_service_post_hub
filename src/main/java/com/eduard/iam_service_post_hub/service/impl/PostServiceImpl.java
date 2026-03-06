package com.eduard.iam_service_post_hub.service.impl;

import com.eduard.iam_service_post_hub.mapper.PostMapper;
import com.eduard.iam_service_post_hub.model.constants.ApiErrorMessage;
import com.eduard.iam_service_post_hub.model.dto.post.PostDTO;
import com.eduard.iam_service_post_hub.model.dto.post.PostSearchDTO;
import com.eduard.iam_service_post_hub.model.entity.Post;
import com.eduard.iam_service_post_hub.model.exception.DataExistException;
import com.eduard.iam_service_post_hub.model.exception.NotFoundException;
import com.eduard.iam_service_post_hub.model.request.post.PostRequest;
import com.eduard.iam_service_post_hub.model.request.post.PostSearchRequest;
import com.eduard.iam_service_post_hub.model.request.post.UpdatePostRequest;
import com.eduard.iam_service_post_hub.model.response.IamResponse;
import com.eduard.iam_service_post_hub.model.response.PaginationResponse;
import com.eduard.iam_service_post_hub.repository.PostRepository;
import com.eduard.iam_service_post_hub.repository.criteria.PostSearchCriteria;
import com.eduard.iam_service_post_hub.service.PostService;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {


    private final PostRepository postRepository;
    private final PostMapper postMapper;

    @Override
    public IamResponse<PostDTO> getById(@NotNull Long id) {
        Post post = postRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new NotFoundException(ApiErrorMessage.POST_NOT_FOUND_BY_ID.getMessage(id)));
        PostDTO postDTO = postMapper.toPostDTO(post);

        return IamResponse.success(postDTO);
    }

    @Override
    public IamResponse<PostDTO> createPost(@NotNull PostRequest postRequest) {
        if (postRepository.existsByTitle(postRequest.getTitle())) {
            throw new DataExistException(ApiErrorMessage.POST_ALREADY_EXISTS.getMessage(postRequest.getTitle()));
        }
        Post post = postMapper.createPost(postRequest);
        Post savedPost = postRepository.save(post);
        PostDTO postDTO = postMapper.toPostDTO(savedPost);
        return IamResponse.success(postDTO);
    }

    @Override
    public IamResponse<PostDTO> updatePost(@NotNull Long id, @NotNull UpdatePostRequest updatePostRequest) {
        Post post = postRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new NotFoundException(ApiErrorMessage.POST_NOT_FOUND_BY_ID.getMessage(id)));

        postMapper.updatePost(post, updatePostRequest);
        post.setUpdated(LocalDateTime.now());
        postRepository.save(post);
        PostDTO postDTO = postMapper.toPostDTO(post);
        return IamResponse.success(postDTO);
    }

    @Override
    public void softDeletePost(Long id) {
        Post post = postRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new NotFoundException(ApiErrorMessage.POST_NOT_FOUND_BY_ID.getMessage(id)));

        post.setDeleted(true);
        postRepository.save(post);
    }

    @Override
    public IamResponse<PaginationResponse<PostSearchDTO>> findAllPosts(Pageable pageable) {
        Page<PostSearchDTO> posts = postRepository.findAll(pageable)
                .map(postMapper::toPostSearchDTO);
        PaginationResponse<PostSearchDTO> paginationResponse = new PaginationResponse<>(
                posts.getContent(),
                new PaginationResponse.Pagination(
                        posts.getTotalElements(),
                        pageable.getPageSize(),
                        posts.getNumber() + 1,
                        posts.getTotalPages()
                )
        );
        return IamResponse.success(paginationResponse);
    }

    @Override
    public IamResponse<PaginationResponse<PostSearchDTO>> searchPosts(PostSearchRequest request, Pageable pageable) {
        Specification<Post> specification = new PostSearchCriteria(request);
        Page<PostSearchDTO> posts = postRepository.findAll(specification, pageable)
                .map(postMapper::toPostSearchDTO);

        PaginationResponse<PostSearchDTO> response = PaginationResponse.<PostSearchDTO>builder()
                .content(posts.getContent())
                .pagination(PaginationResponse.Pagination.builder()
                        .total(posts.getTotalElements())
                        .limit(pageable.getPageSize())
                        .page(posts.getNumber() + 1)
                        .pages(posts.getTotalPages())
                        .build())
                .build();
        return IamResponse.success(response);
    }
}
