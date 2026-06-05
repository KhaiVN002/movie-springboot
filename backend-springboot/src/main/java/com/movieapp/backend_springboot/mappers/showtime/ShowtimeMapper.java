package com.movieapp.backend_springboot.mappers.showtime;

import com.movieapp.backend_springboot.dtos.responses.showtime.ShowtimeDetailResponse;
import com.movieapp.backend_springboot.dtos.responses.showtime.ShowtimeOptionResponse;
import com.movieapp.backend_springboot.entities.showtime.Showtime;
import com.movieapp.backend_springboot.mappers.movie.MovieMapper;
import com.movieapp.backend_springboot.mappers.theater.RoomMapper;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        uses = {
                RoomMapper.class,
                MovieMapper.class,

        }
)
public interface ShowtimeMapper {

    ShowtimeOptionResponse toShowtimeSummaryResponse(Showtime showtime);

    ShowtimeDetailResponse toShowtimeDetailResponse(Showtime showtime);

}
