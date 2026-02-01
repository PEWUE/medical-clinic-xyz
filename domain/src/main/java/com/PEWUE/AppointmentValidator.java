package com.PEWUE;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class AppointmentValidator {

    public static void validateCreateAppointment(Appointment appointment, AppointmentRepositoryPort appointmentRepositoryPort) {
        if (appointment.getStartTime().isAfter(appointment.getEndTime())) {
            throw new InvalidAppointmentTimeException("Appointment start time must be before the end time");
        }

        if (appointment.getStartTime().isBefore(LocalDateTime.now())) {
            throw new InvalidAppointmentTimeException("Appointment start time must be in the future");
        }

        if (appointment.getStartTime().getMinute() % 15 != 0 || appointment.getEndTime().getMinute() % 15 != 0) {
            throw new InvalidAppointmentTimeException("Appointment times must be aligned to 15-minute intervals");
        }

        List<Appointment> conflicts = appointmentRepositoryPort.existsByDoctorIdAndTimeRange(
                appointment.getDoctor().getId(),
                appointment.getStartTime(),
                appointment.getEndTime());

        if (!conflicts.isEmpty()) {
            throw new AppointmentOverlapException(conflicts);
        }
    }

    public static void validateBookAppointment(Appointment appointment) {
        if (appointment.getPatient() != null) {
            throw new AppointmentAlreadyBookedException("The appointment is already taken");
        }
        if (appointment.getStartTime().isBefore(LocalDateTime.now())) {
            throw new InvalidAppointmentTimeException("Appointment start time must be in the future");
        }
    }
}