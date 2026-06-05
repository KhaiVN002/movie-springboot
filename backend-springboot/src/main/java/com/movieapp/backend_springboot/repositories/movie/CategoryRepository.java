package com.movieapp.backend_springboot.repositories.movie;

import com.movieapp.backend_springboot.entities.movie.Category;
import com.movieapp.backend_springboot.repositories.movie.custom.CustomCategoryRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Byte>, CustomCategoryRepository {

    long countByIdIn(List<Byte> ids);

}
