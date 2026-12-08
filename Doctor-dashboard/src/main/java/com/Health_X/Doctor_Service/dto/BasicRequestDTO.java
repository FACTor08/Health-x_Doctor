package com.Health_X.Doctor_Service.dto;

import lombok.Builder;

@Builder

public record BasicRequestDTO(
     String firstname,
     String middleName,
     String lastname
){}
