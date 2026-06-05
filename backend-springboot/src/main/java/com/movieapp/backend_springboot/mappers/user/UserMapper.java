package com.movieapp.backend_springboot.mappers.user;

import com.movieapp.backend_springboot.dtos.requests.user.UserCreationRequest;
import com.movieapp.backend_springboot.dtos.requests.user.UserUpdateRequest;
import com.movieapp.backend_springboot.dtos.responses.user.UserDetailResponse;
import com.movieapp.backend_springboot.dtos.responses.user.UserPreviewResponse;
import com.movieapp.backend_springboot.entities.user.User;
import org.mapstruct.*;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface UserMapper {

    @Mapping(target = "gender", ignore = true)   // 🔥 QUAN TRỌNG
    @Mapping(target = "ward", ignore = true)     // 🔥 QUAN TRỌNG
    User toUser(UserCreationRequest request);

    void updateUser(@MappingTarget User user, UserUpdateRequest request);

    UserDetailResponse toUserDetailResponse(User user);

    UserPreviewResponse toUserPreviewResponse(User user);
}