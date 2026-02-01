package com.PEWUE;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DoctorRepository extends JpaRepository<DoctorEntity, Long> {
    Optional<DoctorEntity> findByUserEmail(String email);

    @Query("""
            select d from Doctor d
            where (:specialization is null or d.specialization = :specialization)
            """)
    Page<DoctorEntity> findByFilters(String specialization, Pageable pageable);
}
