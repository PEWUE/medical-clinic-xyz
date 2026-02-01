package com.PEWUE;

public class FieldsShouldNotBeNullException extends MedClinicException {

    public FieldsShouldNotBeNullException() {
        super("Fields should not be null", 400);
    }
}
