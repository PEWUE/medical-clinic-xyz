package com.PEWUE;

import lombok.Getter;

@Getter
public class MedClinicException extends RuntimeException {
    private final Integer status;

    public MedClinicException(String message, Integer status) {
        super(message);
        this.status = status;
    }
}
