package com.Health_X.Doctor_Service.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.time.LocalDate;

@AllArgsConstructor
@Data
@Entity
@NoArgsConstructor

public class DoctorEntity {
    @Id
    private String id;
    private String firstname;
    private String middleName;
    private String lastname;
    private String email;
    private String phone;
    private String homeAddress;
    private int licenceNumber;
    private LocalDate licenceExpiry;
    private String imageUrl;
    private String imageId;
    private String specialty;
    private String hospitalAddress;
    private String password;
    private boolean isVerified;

}
