package com.PEWUE;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class PatientValidator {

    public static void validateCreatePatient(Patient patient, PatientRepositoryPort patientRepositoryPort) {
        if (patient.getFirstName() == null ||
                patient.getLastName() == null ||
                patient.getIdCardNo() == null ||
                patient.getPhoneNumber() == null ||
                patient.getBirthday() == null ||
                patient.getUser() == null) {
            throw new FieldsShouldNotBeNullException();
        }
        if (patientRepositoryPort.findByIdCardNo(patient.getIdCardNo()).isPresent()) {
            throw new IdCardNumberAlreadyExistsException(patient.getIdCardNo());
        }
    }

    public static void validateEditPatient(Patient updatedPatient) {
        if (updatedPatient.getFirstName() == null ||
                updatedPatient.getLastName() == null ||
                updatedPatient.getPhoneNumber() == null ||
                updatedPatient.getBirthday() == null) {
            throw new FieldsShouldNotBeNullException();
        }
    }
}
