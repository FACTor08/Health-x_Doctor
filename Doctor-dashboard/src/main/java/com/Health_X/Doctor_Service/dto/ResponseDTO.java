package com.Health_X.Doctor_Service.dto;

import lombok.Builder;

@Builder
public record ResponseDTO(
        String id,
        String firstname,
        String lastname,
        String middleName,
        String specialty,
        String hospitalAddress,
        String phone,
        String imageUrl
) {}
