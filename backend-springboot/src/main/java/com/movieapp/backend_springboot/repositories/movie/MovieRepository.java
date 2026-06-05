package com.movieapp.backend_springboot.repositories.movie;

import com.movieapp.backend_springboot.entities.movie.Movie;
import com.movieapp.backend_springboot.repositories.movie.custom.CustomMovieRepository;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Long>, CustomMovieRepository {

}
