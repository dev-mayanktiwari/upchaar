package tech.mayanktiwari.upchaar.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tech.mayanktiwari.upchaar.entity.patient.Patient;

import java.util.Optional;
import java.util.UUID;

public interface PatientRepository extends JpaRepository<Patient, UUID> {

    Optional<Patient> findByUserId(String id);
    boolean existsByUserId(String id);

}
