package com.PEWUE;

public class AppointmentNotFoundException extends MedClinicException {

    public AppointmentNotFoundException(Long appointmentId) {
        super("Appointment with id " + appointmentId + " not found", 404);
    }
}
