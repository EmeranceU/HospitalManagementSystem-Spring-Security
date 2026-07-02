package com.app.hospitalmanagementsystem.controller;

import com.app.hospitalmanagementsystem.dto.PatientRegistrationRequest;
import com.app.hospitalmanagementsystem.dto.PatientRegistrationResponse;
import com.app.hospitalmanagementsystem.service.PatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;

    @PostMapping("/register")
    public ResponseEntity<PatientRegistrationResponse> register(
            @Valid @RequestBody PatientRegistrationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(patientService.registerPatient(request));
    }

}
