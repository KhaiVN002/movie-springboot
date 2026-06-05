package com.movieapp.backend_springboot.dtos.requests.product;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class BranchProductUpdateRequest {

    Byte productStatusId;

}
