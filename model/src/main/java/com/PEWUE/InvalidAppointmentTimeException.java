package com.PEWUE;

public class InvalidAppointmentTimeException extends MedClinicException {

    public InvalidAppointmentTimeException(String message) {
        super(message, 400);
    }
}
