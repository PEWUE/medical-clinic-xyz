package com.PEWUE;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface AppointmentRepositoryPort {

    List<Appointment> existsByDoctorIdAndTimeRange(Long doctorId,
                                                   LocalDateTime start,
                                                   LocalDateTime end);

    PagePojo<Appointment> findAll(AppointmentSearchCriteria appointmentSearchCriteria,
                              PageRequest pageRequest);

    Optional<Appointment> findById(Long appointmentId);

    Appointment save(Appointment appointment);

    void delete(Appointment appointment);
}
