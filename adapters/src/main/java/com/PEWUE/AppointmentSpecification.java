package com.PEWUE;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.springframework.data.jpa.domain.Specification;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class AppointmentSpecification {

    public static Specification<AppointmentEntity> build(AppointmentSearchCriteria criteria) {

        Specification<AppointmentEntity> spec = (root, query, cb) -> null;

        if (criteria.doctorId() != null) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("doctor").get("id"), criteria.doctorId()));
        }
        if (criteria.patientId() != null) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("patient").get("id"), criteria.patientId()));
        }
        if (criteria.specialization() != null) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("doctor").get("specialization"), criteria.specialization()));
        }
        if (criteria.from() != null && criteria.to() != null) {
            spec = spec.and((root, query, cb) -> cb.and(
                    cb.greaterThanOrEqualTo(root.get("startTime"), criteria.from()),
                    cb.lessThanOrEqualTo(root.get("endTime"), criteria.to())
            ));
        }
        if (criteria.freeSlots() != null && criteria.freeSlots()) {
            spec = spec.and((root, query, cb) -> cb.isNull(root.get("patient")));
        }

        return spec;
    }
}
