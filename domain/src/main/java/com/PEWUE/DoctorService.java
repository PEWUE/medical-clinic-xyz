package com.PEWUE;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class DoctorService {
    private final DoctorRepositoryPort doctorRepositoryPort;
    private final UserRepositoryPort userRepositoryPort;

    public PagePojo<Doctor> find(String specialization, PageRequest pageRequest) {
        return doctorRepositoryPort.findByFilters(specialization, pageRequest);
    }

    public Doctor find(String email) {
        return doctorRepositoryPort.findByUserEmail(email)
                .orElseThrow(() -> new DoctorNotFoundException(email));
    }

    public Doctor add(Doctor doctor) {
        DoctorValidator.validateCreateDoctor(doctor);
        assignUserToDoctor(doctor);
        UserValidator.validateCreateUser(doctor.getUser(), userRepositoryPort);
        return doctorRepositoryPort.save(doctor);
    }

    public void delete(String email) {
        Doctor doctor = find(email);
        doctorRepositoryPort.delete(doctor);
    }

    public Doctor edit(String email, Doctor updatedDoctor) {
        Doctor doctor = find(email);
        DoctorValidator.validateEditDoctor(updatedDoctor);
        doctor.edit(updatedDoctor);
        return doctorRepositoryPort.save(doctor);
    }

    private void assignUserToDoctor(Doctor doctor) {
        if (doctor.getUser() != null && doctor.getUser().getId() != null) {
            User existingUser = userRepositoryPort.findById(doctor.getUser().getId())
                    .orElseThrow(() -> new UserNotFoundException(doctor.getUser().getId()));
            doctor.setUser(existingUser);
        }
    }
}
