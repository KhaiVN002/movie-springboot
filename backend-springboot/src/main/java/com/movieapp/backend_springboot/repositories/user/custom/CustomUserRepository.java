package com.movieapp.backend_springboot.repositories.user.custom;

import com.movieapp.backend_springboot.entities.user.User;

public interface CustomUserRepository {
    boolean existsByPhoneOrEmail(String identifier);
}
