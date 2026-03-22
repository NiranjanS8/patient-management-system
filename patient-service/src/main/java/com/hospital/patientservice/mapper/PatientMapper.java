package com.hospital.patientservice.mapper;

import com.hospital.patientservice.dto.PatientResponseDTO;
import com.hospital.patientservice.model.Patient;

public class PatientMapper {

    public static PatientResponseDTO toDTO(Patient patient) {
        PatientResponseDTO dto = new PatientResponseDTO();
        dto.setId(patient.getId().toString());
        dto.setName(patient.getName());
        dto.setEmail(patient.getEmail());
        dto.setAddress(patient.getAddress());
        dto.setDateOfBirth(patient.getDateOfBirth().toString());
        return dto;
    }

//    public static Patient toEntity(PatientResponseDTO dto) {
//        Patient patient = new Patient();
//        patient.setName(dto.getName());
//        patient.setEmail(dto.getEmail());
//        patient.setAddress(dto.getAddress());
//        patient.setDateOfBirth(dto.getDateOfBirth());
//
//        return patient;
//    }


}
