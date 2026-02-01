package com.PEWUE;

import lombok.Builder;

@Builder
public record BookAppointmentCommand(
        Long appointmentId,
        Long patientId
) {
}
