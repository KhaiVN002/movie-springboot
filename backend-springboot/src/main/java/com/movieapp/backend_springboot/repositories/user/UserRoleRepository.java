package com.movieapp.backend_springboot.repositories.user;

import com.movieapp.backend_springboot.entities.user.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRoleRepository extends JpaRepository<UserRole, Short> {

}
