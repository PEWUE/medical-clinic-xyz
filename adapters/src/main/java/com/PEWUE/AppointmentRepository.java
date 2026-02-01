package com.PEWUE;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<AppointmentEntity, Long>, JpaSpecificationExecutor<AppointmentEntity> {

    @Query("""
            select v from AppointmentEntity v
            where v.doctor.id = :doctorId
            and v.startTime < :endTime
            and v.endTime > :startTime
            """)
    List<AppointmentEntity> existsByDoctorIdAndTimeRange(@Param("doctorId") Long doctorId,
                                                   @Param("startTime") LocalDateTime start,
                                                   @Param("endTime") LocalDateTime end);
}
