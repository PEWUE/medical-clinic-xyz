package com.PEWUE;

import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record AppointmentSearchCriteria(
        Long doctorId,
        Long patientId,
        String specialization,
        LocalDateTime from,
        LocalDateTime to,
        Boolean freeSlots
) {
}
