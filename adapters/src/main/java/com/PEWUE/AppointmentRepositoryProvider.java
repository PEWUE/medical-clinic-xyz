package com.PEWUE;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class AppointmentRepositoryProvider implements AppointmentRepositoryPort {

    private final AppointmentRepository appointmentRepository;
    private final AppointmentMapper appointmentMapper;
    private final PageMapper pageMapper;

    @Override
    public List<Appointment> existsByDoctorIdAndTimeRange(Long doctorId, LocalDateTime start, LocalDateTime end) {
        return appointmentRepository.existsByDoctorIdAndTimeRange(doctorId, start, end).stream()
                .map(appointmentMapper::toPojo)
                .toList();
    }

    @Override
    public PagePojo<Appointment> findAll(AppointmentSearchCriteria appointmentSearchCriteria, PageRequest pageRequest) {
        Specification<AppointmentEntity> spec = AppointmentSpecification.build(appointmentSearchCriteria);
        Pageable pageable = org.springframework.data.domain.PageRequest.of(pageRequest.pageNumber(), pageRequest.pageSize());
        Page<AppointmentEntity> page = appointmentRepository.findAll(spec, pageable);
        return pageMapper.toPojo(page, appointmentMapper::toPojo);
    }

    @Override
    public Optional<Appointment> findById(Long appointmentId) {
        return appointmentRepository.findById(appointmentId)
                .map(appointmentMapper::toPojo);
    }

    @Override
    public Appointment save(Appointment appointment) {
        AppointmentEntity entity = appointmentMapper.toEntity(appointment);
        return appointmentMapper.toPojo(appointmentRepository.save(entity));
    }

    @Override
    public void delete(Appointment appointment) {
        AppointmentEntity entity = appointmentMapper.toEntity(appointment);
        appointmentRepository.delete(entity);
    }
}
