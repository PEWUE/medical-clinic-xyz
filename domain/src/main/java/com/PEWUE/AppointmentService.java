package com.PEWUE;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class AppointmentService {
    private final AppointmentRepositoryPort appointmentRepositoryPort;
    private final DoctorRepositoryPort doctorRepositoryPort;
    private final PatientRepositoryPort patientRepositoryPort;

    public PagePojo<Appointment> find(
            AppointmentSearchCriteria appointmentSearchCriteria,
            PageRequest pageRequest) {
        return appointmentRepositoryPort.findAll(appointmentSearchCriteria, pageRequest);
    }

    public Appointment findById(Long appointmentId) {
        return appointmentRepositoryPort.findById(appointmentId)
                .orElseThrow(() -> new AppointmentNotFoundException(appointmentId));
    }

    public Appointment add(AppointmentCreateCommand command) {
        Doctor doctor = doctorRepositoryPort.findById(command.doctorId())
                .orElseThrow(() -> new DoctorNotFoundException(command.doctorId()));
        Appointment freeSlot = Appointment.createNewAppointment(command);
        freeSlot.setDoctor(doctor);
        AppointmentValidator.validateCreateAppointment(freeSlot, appointmentRepositoryPort);
        return appointmentRepositoryPort.save(freeSlot);
    }

    public Appointment book(BookAppointmentCommand command) {
        Appointment appointment = appointmentRepositoryPort.findById(command.appointmentId())
                .orElseThrow(() -> new AppointmentNotFoundException(command.appointmentId()));
        AppointmentValidator.validateBookAppointment(appointment);
        Patient patient = patientRepositoryPort.findById(command.patientId())
                .orElseThrow(() -> new PatientNotFoundException(command.patientId()));
        appointment.setPatient(patient);
        return appointmentRepositoryPort.save(appointment);
    }

    public void cancel(Long appointmentId) {
        Appointment appointment = appointmentRepositoryPort.findById(appointmentId)
                .orElseThrow(() -> new AppointmentNotFoundException(appointmentId));
        appointmentRepositoryPort.delete(appointment);
    }
}