package com.Health_X.Doctor_Service.configuration;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient("SECURITY")
public interface Feign {
    @GetMapping("/auth/docId")
     ResponseEntity<String> getDoctorId();
}
