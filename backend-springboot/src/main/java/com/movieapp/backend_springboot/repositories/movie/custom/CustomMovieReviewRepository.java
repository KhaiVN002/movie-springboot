package com.movieapp.backend_springboot.repositories.movie.custom;

import com.movieapp.backend_springboot.dtos.internal.MovieReviewStats;

import java.util.List;
import java.util.Map;

public interface CustomMovieReviewRepository {

    MovieReviewStats findMovieReviewStatsByMovieId(Long movieId);

    Map<Long, MovieReviewStats> findListMovieReviewsStatsByMovieIds(List<Long> movieIds);

}
