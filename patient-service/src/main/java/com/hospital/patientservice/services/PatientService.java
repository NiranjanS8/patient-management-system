package com.hospital.patientservice.services;

import com.hospital.patientservice.dto.PatientResponseDTO;
import com.hospital.patientservice.model.Patient;
import com.hospital.patientservice.repository.PatientRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {

    private PatientRepo patientRepo;

    public List<PatientResponseDTO> getPatients(){

        List<Patient> patients = patientRepo.findAll();

    }

}
