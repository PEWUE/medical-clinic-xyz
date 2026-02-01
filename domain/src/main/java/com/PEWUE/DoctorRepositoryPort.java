package com.PEWUE;

import java.util.Optional;

public interface DoctorRepositoryPort {

    Optional<Doctor> findByUserEmail(String email);

    PagePojo<Doctor> findByFilters(String specialization, PageRequest pageRequest);

    Optional<Doctor> findById(Long doctorId);

    Doctor save(Doctor doctor);

    void delete(Doctor doctor);
}
