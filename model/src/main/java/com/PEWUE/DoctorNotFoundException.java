package com.PEWUE;

public class DoctorNotFoundException extends MedClinicException {

    public DoctorNotFoundException(String email) {
      super("Doctor with email " + email + " not found", 404);
    }

    public DoctorNotFoundException(Long id) {
        super("Doctor with id " + id + " not found", 404);
    }
}
