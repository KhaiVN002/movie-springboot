package com.movieapp.backend_springboot.mappers.location;

import com.movieapp.backend_springboot.dtos.responses.location.WardDetailResponse;
import org.mapstruct.Mapper;

import com.movieapp.backend_springboot.entities.location.Ward;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface WardMapper {
    
    WardDetailResponse toWardDetailResponse(Ward ward);

}
