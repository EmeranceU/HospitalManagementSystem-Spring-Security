package com.app.hospitalmanagementsystem.service;

import com.app.hospitalmanagementsystem.dto.PatientRegistrationRequest;
import com.app.hospitalmanagementsystem.dto.PatientRegistrationResponse;
import com.app.hospitalmanagementsystem.dto.PatientUpdateRequest;
import com.app.hospitalmanagementsystem.entity.Patient;
import com.app.hospitalmanagementsystem.mapper.PatientMapper;
import com.app.hospitalmanagementsystem.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;
    private final PatientMapper patientMapper;
    private final PasswordEncoder passwordEncoder;

    public PatientRegistrationResponse registerPatient(PatientRegistrationRequest request) {
        if (patientRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }
        Patient patient = patientMapper.toPatient(request);
        patient.setPassword(passwordEncoder.encode(request.getPassword()));
        patient = patientRepository.save(patient);
        return patientMapper.toResponse(patient);
    }

    public PatientRegistrationResponse getPatientById(Long id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Patient not found"));
        return patientMapper.toResponse(patient);
    }

    public List<PatientRegistrationResponse> getAllPatients() {
        return patientRepository.findAll()
                .stream()
                .map(patientMapper::toResponse)
                .toList();
    }

    public PatientRegistrationResponse updatePatient(Long id, PatientUpdateRequest request) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Patient not found"));
        patientMapper.updatePatient(request, patient);
        return patientMapper.toResponse(patientRepository.save(patient));
    }

    public void deletePatient(Long id) {
        if (!patientRepository.existsById(id)) {
            throw new IllegalArgumentException("Patient not found");
        }
        patientRepository.deleteById(id);
    }

}
