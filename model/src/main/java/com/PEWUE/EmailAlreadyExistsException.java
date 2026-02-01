package com.PEWUE;

public class EmailAlreadyExistsException extends MedClinicException {

    public EmailAlreadyExistsException(String email) {
        super("Email " + email + " is already taken", 409);
    }
}
