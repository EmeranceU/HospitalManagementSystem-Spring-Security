package com.app.hospitalmanagementsystem.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class HospitalRegistrationResponse {

    private Long hospitalId;
    private String hospitalName;
    private String telephone;
    private String physicalAddress;
    private Long adminId;
    private String adminFullName;
    private String adminEmail;

}
