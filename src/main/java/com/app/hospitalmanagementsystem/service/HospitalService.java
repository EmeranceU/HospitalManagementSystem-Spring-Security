package com.app.hospitalmanagementsystem.service;

import com.app.hospitalmanagementsystem.dto.HospitalRegistrationRequest;
import com.app.hospitalmanagementsystem.dto.HospitalRegistrationResponse;
import com.app.hospitalmanagementsystem.entity.Administrator;
import com.app.hospitalmanagementsystem.entity.Hospital;
import com.app.hospitalmanagementsystem.mapper.HospitalMapper;
import com.app.hospitalmanagementsystem.repository.AdministratorRepository;
import com.app.hospitalmanagementsystem.repository.HospitalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class HospitalService {

    private final HospitalRepository hospitalRepository;
    private final AdministratorRepository administratorRepository;
    private final HospitalMapper hospitalMapper;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public HospitalRegistrationResponse registerHospital(HospitalRegistrationRequest request) {
        if (hospitalRepository.existsByHospitalName(request.getHospitalName())) {
            throw new IllegalArgumentException("Hospital name already exists");
        }

        if (administratorRepository.existsByEmail(request.getAdminEmail())) {
            throw new IllegalArgumentException("Admin email already exists");
        }

        Hospital hospital = hospitalMapper.toHospital(request);
        hospital = hospitalRepository.save(hospital);

        Administrator admin = hospitalMapper.toAdministrator(request);
        admin.setPassword(passwordEncoder.encode(request.getAdminPassword()));
        admin.setHospitalId(hospital.getId());
        admin = administratorRepository.save(admin);

        return hospitalMapper.toResponse(hospital, admin);
    }

}
