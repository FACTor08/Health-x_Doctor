package com.Health_X.Doctor_Service.service;
import com.Health_X.Doctor_Service.configuration.Feign;
import com.Health_X.Doctor_Service.dto.BasicRequestDTO;
import com.Health_X.Doctor_Service.dto.RequestDocumentDTO;
import com.Health_X.Doctor_Service.dto.ResponseDTO;
import com.Health_X.Doctor_Service.entity.DoctorEntity;
import com.Health_X.Doctor_Service.mapper.DoctorEntityMapper;
import com.Health_X.Doctor_Service.repository.DoctorRepo;
import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RequiredArgsConstructor
@Service
@Slf4j
public class Logic {
    private final DoctorRepo repo;
    private final DoctorEntityMapper mapper;
    private final Cloudinary cloudinary;
    private final Feign feign;

    public ResponseDTO addPersonnel(BasicRequestDTO dto, MultipartFile image) throws IOException {

        if (image == null || image.isEmpty()) {
            throw new IllegalArgumentException("no image file uploaded");
        }
        if (!List.of("image/jpeg","image/png","image/jfif").contains(image.getContentType())) {
            throw new IllegalArgumentException("image type not supported");
        }
        log.info("uploading {} {} profile image to cloudinary", dto.firstname(), dto.lastname());
        Map<String, Object> file = cloudinary.uploader().upload(image.getBytes(), ObjectUtils.asMap(
                "resource_type","image",
                "folder", "health_x/image"
        ));

        String doctorId = feign.getDoctorId().getBody();
        DoctorEntity save = mapper.basicData(dto, file);
        save.setId(doctorId);
        DoctorEntity saved = repo.save(save);
        return mapper.responseDTO(saved);
    }

    public ResponseDTO verifyDoctor(String user, RequestDocumentDTO dto) {
        DoctorEntity verify = repo.findById(user)
                .orElseThrow(() -> new EntityNotFoundException("invalid user id"));

        DoctorEntity verifiedDocument = mapper.verifyByDocuments(user, dto);
        DoctorEntity saved = repo.save(verifiedDocument);
        log.info("user {} verified!", verify.getId());
        return mapper.responseDTO(saved);
    }
    public ResponseDTO profile(String user){
        DoctorEntity profile = repo.findById(user)
                .orElseThrow(() -> new EntityNotFoundException("user id not found"));
        log.info("user {} profile retrieved", profile.getId());
        return mapper.responseDTO(profile);
    }
}
