package com.Health_X.Doctor_Service.controller;

import com.Health_X.Doctor_Service.dto.BasicRequestDTO;
import com.Health_X.Doctor_Service.dto.RequestDocumentDTO;
import com.Health_X.Doctor_Service.dto.ResponseDTO;
import com.Health_X.Doctor_Service.service.Logic;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequiredArgsConstructor
@Slf4j
@RequestMapping("/e-doc")
public class DoctorController {
    private final Logic logic;

    @PreAuthorize("hasRole('Doctor')")
    @PostMapping(value = "/doc/sign-up", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ResponseDTO> addPersonnel(@ModelAttribute BasicRequestDTO dto,
                                                    MultipartFile file) throws IOException {
        log.info("signing up {} {}", dto.firstname(),dto.lastname());
        ResponseDTO basicData = logic.addPersonnel(dto, file);
        return ResponseEntity.ok(basicData);
    }
    @PreAuthorize("hasRole('Doctor')")
    @PostMapping("/profile/verification")
    public ResponseEntity<ResponseDTO> verification(Authentication auth, @RequestBody RequestDocumentDTO dto) {
        String user = auth.getName();
        log.info("verifying {} details", auth.getName());
        ResponseDTO data = logic.verifyDoctor(user, dto);
        return ResponseEntity.ok(data);
    }
    @PreAuthorize("hasRole('Doctor')")
    @GetMapping("/profile")
    public ResponseEntity<ResponseDTO> userProfile(Authentication auth) {
        String user = auth.getName();
        log.info("retrieving {} profile", auth.getName());
        ResponseDTO profile = logic.profile(user);
        return ResponseEntity.ok(profile);
    }
}