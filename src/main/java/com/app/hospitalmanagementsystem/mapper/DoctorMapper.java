package com.app.hospitalmanagementsystem.mapper;

import com.app.hospitalmanagementsystem.dto.DoctorCreateRequest;
import com.app.hospitalmanagementsystem.dto.DoctorResponse;
import com.app.hospitalmanagementsystem.entity.Doctor;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DoctorMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "role", ignore = true)
    Doctor toDoctor(DoctorCreateRequest request);

    DoctorResponse toResponse(Doctor doctor);

}
