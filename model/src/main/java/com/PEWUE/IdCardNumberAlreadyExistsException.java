package com.PEWUE;

public class IdCardNumberAlreadyExistsException extends MedClinicException {

    public IdCardNumberAlreadyExistsException(String idCardNo) {
        super("ID card number: " + idCardNo + " already exists", 409);
    }
}
