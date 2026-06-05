package com.movieapp.backend_springboot.mappers.user;

import com.movieapp.backend_springboot.dtos.responses.user.PermissionResponse;
import com.movieapp.backend_springboot.entities.user.Permission;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PermissionMapper {

    PermissionResponse toPermissionResponse(Permission permission);

}
