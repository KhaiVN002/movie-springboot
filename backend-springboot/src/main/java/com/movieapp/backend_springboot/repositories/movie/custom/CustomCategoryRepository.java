package com.movieapp.backend_springboot.repositories.movie.custom;

import com.movieapp.backend_springboot.entities.movie.Category;

import java.util.List;

public interface CustomCategoryRepository {

    List<Category> findByMovieId(Long movieId);

}
