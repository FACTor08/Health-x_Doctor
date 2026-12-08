package com.Health_X.Doctor_Service.repository;

import com.Health_X.Doctor_Service.entity.DoctorEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DoctorRepo extends JpaRepository<DoctorEntity, String> {
}
