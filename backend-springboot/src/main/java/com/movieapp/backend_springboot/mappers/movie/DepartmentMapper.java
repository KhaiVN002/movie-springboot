package com.movieapp.backend_springboot.mappers.movie;

import com.movieapp.backend_springboot.dtos.responses.movie.DepartmentResponse;
import com.movieapp.backend_springboot.entities.movie.Department;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface DepartmentMapper {

    DepartmentResponse toDepartmentResponse(Department department);

}
