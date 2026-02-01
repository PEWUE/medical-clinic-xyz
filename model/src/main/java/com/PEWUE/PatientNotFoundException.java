package com.PEWUE;

public class PatientNotFoundException extends MedClinicException {

    public PatientNotFoundException(String email) {
        super("Patient with email " + email + " not found", 404);
    }

    public PatientNotFoundException(Long id) {
        super("Patient with id " + id + " not found", 404);
    }
}
