package com.app.hospitalmanagementsystem.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PatientUpdateRequest {

    @NotBlank
    private String fullName;

    private String phoneNumber;

}
