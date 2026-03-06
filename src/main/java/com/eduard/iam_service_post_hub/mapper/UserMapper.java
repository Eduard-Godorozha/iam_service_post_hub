package com.eduard.iam_service_post_hub.mapper;

import com.eduard.iam_service_post_hub.model.dto.user.UserDTO;
import com.eduard.iam_service_post_hub.model.entity.User;
import com.eduard.iam_service_post_hub.model.enums.RegistrationStatus;
import com.eduard.iam_service_post_hub.model.request.user.NewUserRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(
        componentModel = "string",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
        imports = {RegistrationStatus.class, Object.class}
)
public interface UserMapper {

    UserDTO toDto(User user);

    @Mapping(target = "id",  ignore = true)
    @Mapping(target = "created", ignore = true)
    @Mapping(target = "registrationStatus", expression = "java(RegistrationStatus.ACTIVE)")
    User createUser(NewUserRequest newUserRequest);
}
