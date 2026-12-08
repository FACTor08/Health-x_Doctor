package com.Health_X.Doctor_Service.mapper;

import com.Health_X.Doctor_Service.dto.BasicRequestDTO;
import com.Health_X.Doctor_Service.dto.RequestDocumentDTO;
import com.Health_X.Doctor_Service.dto.ResponseDTO;
import com.Health_X.Doctor_Service.entity.DoctorEntity;
import com.Health_X.Doctor_Service.repository.DoctorRepo;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;
@Component
@RequiredArgsConstructor
public class DoctorEntityMapper {
    private final DoctorRepo doctorRepo;




    public DoctorEntity basicData(@NotBlank BasicRequestDTO requestDTO, Map<String, Object> image) {
        DoctorEntity doctorEntity = new DoctorEntity();

        if(requestDTO.firstname().isEmpty() || requestDTO.lastname().isEmpty()){
            throw new IllegalArgumentException("Firstname and lastname cannot be empty");
        }
        doctorEntity.setImageUrl((String) image.get("secure_url"));
        doctorEntity.setImageId((String) image.get("public_id"));
        doctorEntity.setFirstname(requestDTO.firstname());
        doctorEntity.setLastname(requestDTO.lastname());
        doctorEntity.setMiddleName(requestDTO.middleName());
        doctorEntity.setVerified(false);
        return doctorEntity;
    }

    public DoctorEntity verifyByDocuments(String user, @NotBlank RequestDocumentDTO documentDTO){
        DoctorEntity doctorEntity = doctorRepo.findById(user)
                .orElseThrow(()-> new IllegalArgumentException("invalid Id"));

        doctorEntity.setLicenceNumber(documentDTO.licenceNumber());
        doctorEntity.setLicenceExpiry(documentDTO.licenceExpiry());
        doctorEntity.setSpecialty(documentDTO.specialty());
        doctorEntity.setHomeAddress(documentDTO.homeAddress());
        doctorEntity.setHospitalAddress(documentDTO.hospitalAddress());
        doctorEntity.setPhone(documentDTO.phone());
        doctorEntity.setVerified(true);
        return doctorEntity;
    }

    public ResponseDTO responseDTO(DoctorEntity doctorEntity){
        return ResponseDTO.builder()
                .id(doctorEntity.getId())
                .firstname(doctorEntity.getFirstname())
                .middleName(doctorEntity.getMiddleName())
                .lastname(doctorEntity.getLastname())
                .specialty(doctorEntity.getSpecialty())
                .phone(doctorEntity.getPhone())
                .imageUrl(doctorEntity.getImageUrl())
                .hospitalAddress(doctorEntity.getHospitalAddress())
                .build();
    }
}
