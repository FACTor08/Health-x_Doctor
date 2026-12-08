package com.Health_X.Doctor_Service.dto;

import jakarta.validation.constraints.Future;
import lombok.Builder;

import java.time.LocalDate;

@Builder
public record RequestDocumentDTO(
                                 String phone,
                                 String homeAddress,
                                 int licenceNumber,
                              @Future(message = "license is due for renewal") LocalDate licenceExpiry,
                                 String specialty,
                                 String hospitalAddress) {
}
