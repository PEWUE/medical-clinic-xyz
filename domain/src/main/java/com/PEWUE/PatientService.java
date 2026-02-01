package com.PEWUE;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class PatientService {
    private final PatientRepositoryPort patientRepositoryPort;
    private final UserRepositoryPort userRepositoryPort;

    public PagePojo<Patient> find(PageRequest pageRequest) {
        return patientRepositoryPort.findAll(pageRequest);
    }

    public Patient find(String email) {
        return patientRepositoryPort.findByUserEmail(email)
                .orElseThrow(() -> new PatientNotFoundException(email));
    }

    public Patient add(Patient patient) {
        PatientValidator.validateCreatePatient(patient, patientRepositoryPort);
        assignUserToPatient(patient);
        UserValidator.validateCreateUser(patient.getUser(), userRepositoryPort);
        return patientRepositoryPort.save(patient);
    }

    public void delete(String email) {
        Patient patient = find(email);
        patientRepositoryPort.delete(patient);
    }

    public Patient edit(String email, Patient updatedPatient) {
        Patient patient = find(email);
        PatientValidator.validateEditPatient(updatedPatient);
        patient.edit(updatedPatient);
        return patientRepositoryPort.save(patient);
    }

    private void assignUserToPatient(Patient patient) {
        if (patient.getUser() != null && patient.getUser().getId() != null) {
            User existingUser = userRepositoryPort.findById(patient.getUser().getId())
                    .orElseThrow(() -> new UserNotFoundException(patient.getUser().getId()));
            patient.setUser(existingUser);
        }
    }
}