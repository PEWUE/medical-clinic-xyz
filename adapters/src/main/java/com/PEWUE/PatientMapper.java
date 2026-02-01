package com.PEWUE;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PatientMapper {

    @Mapping(source = "appointments", target = "appointmentsIds", qualifiedByName = "appointmentsToIds")
    PatientDto toDto(Patient patient);

    Patient toEntity(PatientCreateCommand command);

    Patient toEntity(PatientEditCommand command);

    Patient toPojo(PatientEntity entity);

    PatientEntity toEntity(Patient pojo);

    @Named("appointmentsToIds")
    default List<Long> appointmentsToIds(List<Appointment> appointments) {
        return appointments.stream()
                .map(Appointment::getId)
                .toList();
    }
}
