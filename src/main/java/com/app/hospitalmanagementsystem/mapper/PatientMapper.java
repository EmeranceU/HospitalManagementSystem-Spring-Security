package com.app.hospitalmanagementsystem.mapper;

import com.app.hospitalmanagementsystem.dto.PatientRegistrationRequest;
import com.app.hospitalmanagementsystem.dto.PatientRegistrationResponse;
import com.app.hospitalmanagementsystem.dto.PatientUpdateRequest;
import com.app.hospitalmanagementsystem.entity.Patient;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface PatientMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "role", ignore = true)
    Patient toPatient(PatientRegistrationRequest request);

    @Mapping(source = "role", target = "role", resultType = String.class)
    PatientRegistrationResponse toResponse(Patient patient);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "email", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "role", ignore = true)
    void updatePatient(PatientUpdateRequest request, @MappingTarget Patient patient);

}
