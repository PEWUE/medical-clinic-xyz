package com.PEWUE;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AppointmentMapper {

    @Mapping(source = "doctor.id", target = "doctorId")
    @Mapping(source = "patient.id", target = "patientId")
    AppointmentDto toDto(Appointment appointment);

    Appointment toPojo(AppointmentEntity entity);

    AppointmentEntity toEntity(Appointment pojo);
}
