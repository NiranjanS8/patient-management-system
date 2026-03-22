package com.hospital.patientservice.services;

import com.hospital.patientservice.dto.PatientRequestDTO;
import com.hospital.patientservice.dto.PatientResponseDTO;
import com.hospital.patientservice.mapper.PatientMapper;
import com.hospital.patientservice.model.Patient;
import com.hospital.patientservice.repository.PatientRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {

    private final PatientRepo patientRepo;

    public PatientService(PatientRepo patientRepo) {
        this.patientRepo = patientRepo;
    }

    public List<PatientResponseDTO> getPatients(){

        List<Patient> patients = patientRepo.findAll();

        List<PatientResponseDTO> patientResponseDTOS =
                patients.stream().map(PatientMapper::toDTO).toList();

        return patientResponseDTOS;

    }

    public PatientResponseDTO createPatient(PatientRequestDTO patientRequestDTO){

        Patient newPatient = patientRepo.save(
                PatientMapper.toModel(patientRequestDTO)
        );

        return  PatientMapper.toDTO(newPatient);
    }

}
