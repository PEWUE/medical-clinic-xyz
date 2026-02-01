package com.PEWUE;

public class UsernameAlreadyExistsException extends MedClinicException {

    public UsernameAlreadyExistsException(String username) {
        super("Username " + username + " is already taken", 409);
    }
}
