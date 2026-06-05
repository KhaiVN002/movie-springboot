package com.movieapp.backend_springboot.repositories.theater;

import com.movieapp.backend_springboot.entities.theater.RoomType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoomTypeRepository extends JpaRepository<RoomType, Byte> {
}
