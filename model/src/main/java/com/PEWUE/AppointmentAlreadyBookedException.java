package com.PEWUE;

public class AppointmentAlreadyBookedException extends MedClinicException {

    public AppointmentAlreadyBookedException(String message) {
        super(message, 409);
    }
}
