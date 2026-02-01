package com.PEWUE;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class PatientRepositoryProvider implements PatientRepositoryPort {

    private final PatientRepository patientRepository;
    private final PatientMapper patientMapper;
    private final PageMapper pageMapper;

    @Override
    public Optional<Patient> findByUserEmail(String email) {
        return patientRepository.findByUserEmail(email)
                .map(patientMapper::toPojo);
    }

    @Override
    public Optional<Patient> findByIdCardNo(String idCardNo) {
        return patientRepository.findByIdCardNo(idCardNo)
                .map(patientMapper::toPojo);
    }

    @Override
    public Optional<Patient> findById(Long patientId) {
        return patientRepository.findById(patientId)
                .map(patientMapper::toPojo);
    }

    @Override
    public PagePojo<Patient> findAll(PageRequest pageRequest) {
        Pageable pageable = org.springframework.data.domain.PageRequest.of(pageRequest.pageNumber(), pageRequest.pageSize());
        Page<PatientEntity> page = patientRepository.findAll(pageable);
        return pageMapper.toPojo(page, patientMapper::toPojo);
    }

    @Override
    public void delete(Patient patient) {
        PatientEntity entity = patientMapper.toEntity(patient);
        patientRepository.delete(entity);
    }

    @Override
    public Patient save(Patient patient) {
        PatientEntity entity = patientMapper.toEntity(patient);
        return patientMapper.toPojo(patientRepository.save(entity));
    }
}
