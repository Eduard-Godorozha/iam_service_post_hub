package com.eduard.iam_service_post_hub.mapper;

import com.eduard.iam_service_post_hub.model.dto.post.PostDTO;
import com.eduard.iam_service_post_hub.model.dto.post.PostSearchDTO;
import com.eduard.iam_service_post_hub.model.entity.Post;
import com.eduard.iam_service_post_hub.model.request.post.PostRequest;
import com.eduard.iam_service_post_hub.model.request.post.UpdatePostRequest;
import org.hibernate.type.descriptor.DateTimeUtils;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(
        componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
        imports = {DateTimeUtils.class, Object.class}
)
public interface PostMapper {

    PostDTO toPostDTO(Post post);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "created", ignore = true)
    Post createPost(PostRequest postRequest);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "created", ignore = true)
    void updatePost(@MappingTarget Post post, UpdatePostRequest updatePostRequest);

    @Mapping(source = "deleted", target = "isDeleted")
    PostSearchDTO toPostSearchDTO(Post post);
}
