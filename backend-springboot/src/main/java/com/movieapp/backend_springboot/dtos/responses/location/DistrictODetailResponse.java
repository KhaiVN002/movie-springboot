package com.movieapp.backend_springboot.dtos.responses.location;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class DistrictODetailResponse {

    Integer id;
    String name;
    ProvinceDetailResponse province;

}
