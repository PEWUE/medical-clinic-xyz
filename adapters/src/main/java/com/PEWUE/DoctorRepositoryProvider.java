package com.PEWUE;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class DoctorRepositoryProvider implements DoctorRepositoryPort {

    private final DoctorRepository doctorRepository;
    private final DoctorMapper doctorMapper;
    private final PageMapper pageMapper;

    @Override
    public Optional<Doctor> findByUserEmail(String email) {
        return doctorRepository.findByUserEmail(email)
                .map(doctorMapper::toPojo);
    }

    @Override
    public PagePojo<Doctor> findByFilters(String specialization, PageRequest pageRequest) {
        Pageable pageable = org.springframework.data.domain.PageRequest.of(pageRequest.pageNumber(), pageRequest.pageSize());
        Page<DoctorEntity> page = doctorRepository.findByFilters(specialization, pageable);
        return pageMapper.toPojo(page, doctorMapper::toPojo);
    }

    @Override
    public Optional<Doctor> findById(Long doctorId) {
        return doctorRepository.findById(doctorId)
                .map(doctorMapper::toPojo);
    }

    @Override
    public Doctor save(Doctor doctor) {
        DoctorEntity entity = doctorMapper.toEntity(doctor);
        return doctorMapper.toPojo(doctorRepository.save(entity));
    }

    @Override
    public void delete(Doctor doctor) {
        DoctorEntity entity = doctorMapper.toEntity(doctor);
        doctorRepository.delete(entity);
    }
}
