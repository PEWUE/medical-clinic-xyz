package com.PEWUE;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Getter
public class AppointmentOverlapException extends MedClinicException {

    private final List<Appointment> conflicts;

    public AppointmentOverlapException(String message) {
        super(message, 409);
        this.conflicts = new ArrayList<>();
    }

    public AppointmentOverlapException(List<Appointment> conflicts) {
        super(buildMessage(conflicts), 409);
        this.conflicts = conflicts;
    }

    private static String buildMessage(List<Appointment> conflicts) {
        return "The appointment time overlaps with existing appointments: " +
                conflicts.stream()
                        .map(a -> "Appointment[id=" + a.getId() + ", start=" + a.getStartTime() + ", end=" + a.getEndTime() + "]")
                        .collect(Collectors.joining("; "));
    }
}
