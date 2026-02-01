package com.PEWUE;

import lombok.Builder;

@Builder
public record DoctorEditCommand(
        String firstName,
        String lastName,
        String specialization
) {
}
