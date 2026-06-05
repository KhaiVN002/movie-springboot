package com.movieapp.backend_springboot.mappers.location;

import com.movieapp.backend_springboot.dtos.responses.location.ProvinceDetailResponse;
import org.mapstruct.Mapper;

import com.movieapp.backend_springboot.entities.location.Province;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface ProvinceMapper {

    ProvinceDetailResponse toProvinceDetailResponse(Province province);

}
