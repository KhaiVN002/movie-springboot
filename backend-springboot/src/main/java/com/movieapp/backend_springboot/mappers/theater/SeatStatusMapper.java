package com.movieapp.backend_springboot.mappers.theater;

import com.movieapp.backend_springboot.dtos.responses.theater.SeatStatusResponse;
import com.movieapp.backend_springboot.entities.theater.SeatStatus;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface SeatStatusMapper {

    SeatStatusResponse toSeatStatusSummaryResponse(SeatStatus seatStatus);

}
