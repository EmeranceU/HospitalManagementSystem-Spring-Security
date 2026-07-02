package com.app.hospitalmanagementsystem.mapper;

import com.app.hospitalmanagementsystem.dto.HospitalRegistrationRequest;
import com.app.hospitalmanagementsystem.dto.HospitalRegistrationResponse;
import com.app.hospitalmanagementsystem.dto.HospitalResponse;
import com.app.hospitalmanagementsystem.dto.HospitalUpdateRequest;
import com.app.hospitalmanagementsystem.entity.Administrator;
import com.app.hospitalmanagementsystem.entity.Hospital;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface HospitalMapper {

    @Mapping(source = "hospitalName", target = "hospitalName")
    @Mapping(source = "telephone", target = "telephone")
    @Mapping(source = "physicalAddress", target = "physicalAddress")
    Hospital toHospital(HospitalRegistrationRequest request);

    @Mapping(source = "adminFullName", target = "fullName")
    @Mapping(source = "adminEmail", target = "email")
    @Mapping(source = "adminPhoneNumber", target = "phoneNumber")
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "role", ignore = true)
    @Mapping(target = "hospitalId", ignore = true)
    @Mapping(target = "id", ignore = true)
    Administrator toAdministrator(HospitalRegistrationRequest request);

    @Mapping(source = "hospital.id", target = "hospitalId")
    @Mapping(source = "hospital.hospitalName", target = "hospitalName")
    @Mapping(source = "hospital.telephone", target = "telephone")
    @Mapping(source = "hospital.physicalAddress", target = "physicalAddress")
    @Mapping(source = "admin.id", target = "adminId")
    @Mapping(source = "admin.fullName", target = "adminFullName")
    @Mapping(source = "admin.email", target = "adminEmail")
    HospitalRegistrationResponse toResponse(Hospital hospital, Administrator admin);

    HospitalResponse toHospitalResponse(Hospital hospital);

    @Mapping(target = "id", ignore = true)
    void updateHospital(HospitalUpdateRequest request, @MappingTarget Hospital hospital);

}
