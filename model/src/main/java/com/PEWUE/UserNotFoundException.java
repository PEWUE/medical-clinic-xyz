package com.PEWUE;

public class UserNotFoundException extends MedClinicException {

    public UserNotFoundException(Long id) {
        super("User with id " + id + " not found", 404);
    }
}
