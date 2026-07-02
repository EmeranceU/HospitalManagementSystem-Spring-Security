package com.app.hospitalmanagementsystem.mapper;

import com.app.hospitalmanagementsystem.dto.PatientRegistrationRequest;
import com.app.hospitalmanagementsystem.dto.PatientRegistrationResponse;
import com.app.hospitalmanagementsystem.entity.Patient;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PatientMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "role", ignore = true)
    Patient toPatient(PatientRegistrationRequest request);

    @Mapping(source = "role", target = "role", resultType = String.class)
    PatientRegistrationResponse toResponse(Patient patient);

}
