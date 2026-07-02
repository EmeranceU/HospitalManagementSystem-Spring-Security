package com.app.hospitalmanagementsystem.controller;

import com.app.hospitalmanagementsystem.dto.HospitalRegistrationRequest;
import com.app.hospitalmanagementsystem.dto.HospitalRegistrationResponse;
import com.app.hospitalmanagementsystem.service.HospitalService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/hospitals")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class HospitalController {

    private final HospitalService hospitalService;

    @PostMapping("/register")
    public ResponseEntity<HospitalRegistrationResponse> register(
            @Valid @RequestBody HospitalRegistrationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(hospitalService.registerHospital(request));
    }

}
