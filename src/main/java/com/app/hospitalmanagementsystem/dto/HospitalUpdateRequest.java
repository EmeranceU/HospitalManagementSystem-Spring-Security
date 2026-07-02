package com.app.hospitalmanagementsystem.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class HospitalUpdateRequest {

    @NotBlank
    private String hospitalName;

    private String telephone;

    private String physicalAddress;

}
