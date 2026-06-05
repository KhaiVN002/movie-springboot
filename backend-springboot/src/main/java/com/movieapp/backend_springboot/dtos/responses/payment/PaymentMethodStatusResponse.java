package com.movieapp.backend_springboot.dtos.responses.payment;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PaymentMethodStatusResponse {

    Byte id;
    String name;

}
