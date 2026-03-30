package com.hospital.patientservice.services;

import com.hospital.patientservice.dto.PatientRequestDTO;
import com.hospital.patientservice.dto.PatientResponseDTO;
import com.hospital.patientservice.exceptions.EmailAlreadyExistsException;
import com.hospital.patientservice.exceptions.PatientNotFoundException;
import com.hospital.patientservice.grpc.BillingServiceGrpcClient;
import com.hospital.patientservice.mapper.PatientMapper;
import com.hospital.patientservice.model.Patient;
import com.hospital.patientservice.repository.PatientRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class PatientService {

    private final PatientRepo patientRepo;
    private final BillingServiceGrpcClient billingServiceGrpcClient;

    public PatientService(PatientRepo patientRepo, BillingServiceGrpcClient billingServiceGrpcClient) {
        this.patientRepo = patientRepo;
        this.billingServiceGrpcClient = billingServiceGrpcClient;
    }



    public List<PatientResponseDTO> getPatients(){

        List<Patient> patients = patientRepo.findAll();

        List<PatientResponseDTO> patientResponseDTOS =
                patients.stream().map(PatientMapper::toDTO).toList();

        return patientResponseDTOS;

    }

    public PatientResponseDTO createPatient(PatientRequestDTO patientRequestDTO){

        if(patientRepo.existsByEmail(patientRequestDTO.getEmail())){
            throw new EmailAlreadyExistsException("A patient with "
                    + patientRequestDTO.getEmail() + " mail already exists");
        }

        Patient newPatient = patientRepo.save(
                PatientMapper.toModel(patientRequestDTO)
        );

        billingServiceGrpcClient.createBillingAccount(newPatient.getId().toString(), newPatient.getName(), newPatient.getEmail());


        return  PatientMapper.toDTO(newPatient);
    }

    public PatientResponseDTO updatePatient(UUID id, PatientRequestDTO patientRequestDTO){
        Patient patient = patientRepo.findById(id).orElseThrow(() -> new PatientNotFoundException("Patient not found with ID: "+ id));

        if(patientRepo.existsByEmailAndIdNot(patientRequestDTO.getEmail(), id)){
            throw new EmailAlreadyExistsException("A patient with "
                    + patientRequestDTO.getEmail() + " mail already exists");
        }

        patient.setName(patientRequestDTO.getName());
        patient.setAddress(patientRequestDTO.getAddress());
        patient.setEmail(patientRequestDTO.getEmail());
        patient.setDateOfBirth(patientRequestDTO.getDateOfBirth());

        Patient updatedPatient = patientRepo.save(patient);

        return PatientMapper.toDTO(updatedPatient);
    }
    public void deletePatient(UUID id){
        Patient patient = patientRepo.findById(id).orElseThrow(() -> new PatientNotFoundException("Patient not found with ID: "+ id));

        patientRepo.deleteById(id);
    }






}
