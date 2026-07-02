package com.app.hospitalmanagementsystem.service;

import com.app.hospitalmanagementsystem.dto.LoginRequest;
import com.app.hospitalmanagementsystem.dto.LoginResponse;
import com.app.hospitalmanagementsystem.repository.AdministratorRepository;
import com.app.hospitalmanagementsystem.repository.DoctorRepository;
import com.app.hospitalmanagementsystem.repository.PatientRepository;
import com.app.hospitalmanagementsystem.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationService {

    private final AdministratorRepository administratorRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public LoginResponse login(LoginRequest request) {
        // Check Administrator
        var adminOpt = administratorRepository.findByEmail(request.getEmail());
        if (adminOpt.isPresent()) {
            var admin = adminOpt.get();
            if (!passwordEncoder.matches(request.getPassword(), admin.getPassword())) {
                throw new IllegalArgumentException("Invalid credentials");
            }
            String token = jwtService.generateToken(admin.getEmail(), admin.getRole().name());
            return LoginResponse.builder()
                    .token(token)
                    .email(admin.getEmail())
                    .role(admin.getRole().name())
                    .build();
        }

        // Check Patient
        var patientOpt = patientRepository.findByEmail(request.getEmail());
        if (patientOpt.isPresent()) {
            var patient = patientOpt.get();
            if (!passwordEncoder.matches(request.getPassword(), patient.getPassword())) {
                throw new IllegalArgumentException("Invalid credentials");
            }
            String token = jwtService.generateToken(patient.getEmail(), patient.getRole().name());
            return LoginResponse.builder()
                    .token(token)
                    .email(patient.getEmail())
                    .role(patient.getRole().name())
                    .build();
        }

        // Check Doctor
        var doctorOpt = doctorRepository.findByEmail(request.getEmail());
        if (doctorOpt.isPresent()) {
            var doctor = doctorOpt.get();
            if (!passwordEncoder.matches(request.getPassword(), doctor.getPassword())) {
                throw new IllegalArgumentException("Invalid credentials");
            }
            String token = jwtService.generateToken(doctor.getEmail(), doctor.getRole().name());
            return LoginResponse.builder()
                    .token(token)
                    .email(doctor.getEmail())
                    .role(doctor.getRole().name())
                    .build();
        }

        throw new IllegalArgumentException("Invalid credentials");
    }

}
