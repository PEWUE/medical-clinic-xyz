package com.PEWUE;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;

@Mapper(componentModel = "spring")
public interface DoctorMapper {

    @Mapping(source = "institutions", target = "institutionsIds", qualifiedByName = "institutionsToIds")
    @Mapping(source = "appointments", target = "appointmentsIds", qualifiedByName = "appointmentsToIds")
    DoctorDto toDto(Doctor doctor);

    Doctor toEntity(DoctorCreateCommand command);

    Doctor toEntity(DoctorEditCommand command);

    Doctor toPojo(DoctorEntity entity);

    DoctorEntity toEntity(Doctor pojo);

    @Named("institutionsToIds")
    default List<Long> institutionsToIds(List<Institution> institutions) {
        return institutions.stream()
                .map(Institution::getId)
                .toList();
    }

    @Named("appointmentsToIds")
    default List<Long> appointmentsToIds(List<Appointment> appointments) {
        return appointments.stream()
                .map(Appointment::getId)
                .toList();
    }
 }
