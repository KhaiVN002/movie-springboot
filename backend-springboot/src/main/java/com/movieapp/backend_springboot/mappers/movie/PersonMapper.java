package com.movieapp.backend_springboot.mappers.movie;

import com.movieapp.backend_springboot.dtos.responses.movie.PersonPreviewResponse;
import com.movieapp.backend_springboot.entities.movie.Person;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface PersonMapper {

    PersonPreviewResponse toPersonPreviewResponse(Person person);

}
