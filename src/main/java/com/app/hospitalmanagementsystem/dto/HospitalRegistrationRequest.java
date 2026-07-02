package com.app.hospitalmanagementsystem.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class HospitalRegistrationRequest {

    @NotBlank
    private String hospitalName;

    private String telephone;

    private String physicalAddress;

    @NotBlank
    private String adminFullName;

    @NotBlank
    @Email
    private String adminEmail;

    @NotBlank
    private String adminPassword;

    private String adminPhoneNumber;

}
