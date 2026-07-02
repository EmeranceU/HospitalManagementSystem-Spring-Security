package com.app.hospitalmanagementsystem.service;

import com.app.hospitalmanagementsystem.dto.DoctorCreateRequest;
import com.app.hospitalmanagementsystem.dto.DoctorResponse;
import com.app.hospitalmanagementsystem.entity.Doctor;
import com.app.hospitalmanagementsystem.mapper.DoctorMapper;
import com.app.hospitalmanagementsystem.repository.DoctorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final DoctorMapper doctorMapper;
    private final PasswordEncoder passwordEncoder;

    public DoctorResponse createDoctor(DoctorCreateRequest request) {
        if (doctorRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }

        Doctor doctor = doctorMapper.toDoctor(request);
        doctor.setPassword(passwordEncoder.encode(request.getPassword()));
        doctor = doctorRepository.save(doctor);

        return doctorMapper.toResponse(doctor);
    }

}
