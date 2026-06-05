package com.movieapp.backend_springboot.services.movie;

import com.movieapp.backend_springboot.dtos.responses.movie.MovieImageResponse;
import com.movieapp.backend_springboot.mappers.movie.MovieImageMapper;
import com.movieapp.backend_springboot.repositories.movie.MovieImageRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class MovieImageService {

    MovieImageRepository movieImageRepository;

    MovieImageMapper movieImageMapper;

    public Page<MovieImageResponse> getMovieImageByMovieId(Long movieId, Pageable pageable) {
        return movieImageRepository.findByMovieId(movieId, pageable)
                .map(movieImageMapper::toMovieImageResponse);
    }

}
