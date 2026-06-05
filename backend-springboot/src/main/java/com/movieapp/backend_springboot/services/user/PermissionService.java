package com.movieapp.backend_springboot.services.user;

import com.movieapp.backend_springboot.dtos.responses.user.PermissionResponse;
import com.movieapp.backend_springboot.entities.user.Permission;
import com.movieapp.backend_springboot.exceptions.GeneralException;
import com.movieapp.backend_springboot.exceptions.ResponseCode;
import com.movieapp.backend_springboot.mappers.user.PermissionMapper;
import org.springframework.stereotype.Service;

import com.movieapp.backend_springboot.repositories.user.PermissionRepository;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class PermissionService {
    
    PermissionRepository permissionRepository;
    PermissionMapper permissionMapper;

    public List<PermissionResponse> getAllPermissions() {
        return permissionRepository.findAll().stream().map(permissionMapper::toPermissionResponse).toList();
    }

    public PermissionResponse getPermission(Short permissionId) {
        Permission permission = permissionRepository.findById(permissionId)
                .orElseThrow(() -> new GeneralException(ResponseCode.PERMISSION_NOT_FOUND));
        return permissionMapper.toPermissionResponse(permission);
    }


}
