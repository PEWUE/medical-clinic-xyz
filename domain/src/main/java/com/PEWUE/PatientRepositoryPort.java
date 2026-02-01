package com.PEWUE;

import java.util.Optional;

public interface PatientRepositoryPort {

    Optional<Patient> findByUserEmail(String email);

    Optional<Patient> findByIdCardNo(String idCardNo);

    Optional<Patient> findById(Long patientId);

    PagePojo<Patient> findAll(PageRequest pageRequest);

    void delete(Patient patient);

    Patient save(Patient patient);
}
