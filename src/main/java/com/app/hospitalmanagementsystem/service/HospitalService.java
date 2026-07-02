package com.app.hospitalmanagementsystem.service;

import com.app.hospitalmanagementsystem.dto.HospitalRegistrationRequest;
import com.app.hospitalmanagementsystem.dto.HospitalRegistrationResponse;
import com.app.hospitalmanagementsystem.dto.HospitalResponse;
import com.app.hospitalmanagementsystem.dto.HospitalUpdateRequest;
import com.app.hospitalmanagementsystem.entity.Administrator;
import com.app.hospitalmanagementsystem.entity.Hospital;
import com.app.hospitalmanagementsystem.mapper.HospitalMapper;
import com.app.hospitalmanagementsystem.repository.AdministratorRepository;
import com.app.hospitalmanagementsystem.repository.HospitalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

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

    public HospitalResponse getHospitalById(Long id) {
        Hospital hospital = hospitalRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Hospital not found"));
        return hospitalMapper.toHospitalResponse(hospital);
    }

    public List<HospitalResponse> getAllHospitals() {
        return hospitalRepository.findAll()
                .stream()
                .map(hospitalMapper::toHospitalResponse)
                .toList();
    }

    @Transactional
    public HospitalResponse updateHospital(Long id, HospitalUpdateRequest request) {
        Hospital hospital = hospitalRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Hospital not found"));

        if (!hospital.getHospitalName().equals(request.getHospitalName()) &&
                hospitalRepository.existsByHospitalName(request.getHospitalName())) {
            throw new IllegalArgumentException("Hospital name already exists");
        }

        hospitalMapper.updateHospital(request, hospital);
        return hospitalMapper.toHospitalResponse(hospitalRepository.save(hospital));
    }

    public void deleteHospital(Long id) {
        if (!hospitalRepository.existsById(id)) {
            throw new IllegalArgumentException("Hospital not found");
        }
        hospitalRepository.deleteById(id);
    }

}
