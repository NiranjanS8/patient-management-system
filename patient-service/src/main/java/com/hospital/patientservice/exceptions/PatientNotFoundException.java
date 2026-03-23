package com.hospital.patientservice.exceptions;

import java.util.UUID;

public class PatientNotFoundException extends RuntimeException {
    public PatientNotFoundException(String ex) {
        super(ex);
    }
}
