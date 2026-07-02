package com.app.hospitalmanagementsystem.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class DoctorResponse {

    private Long id;
    private String fullName;
    private String email;
    private String phoneNumber;
    private String specialization;
    private String role;

}
