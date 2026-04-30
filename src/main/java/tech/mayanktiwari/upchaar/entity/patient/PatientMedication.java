package tech.mayanktiwari.upchaar.entity.patient;

import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import tech.mayanktiwari.upchaar.common.constants.MedicalDataSource;
import tech.mayanktiwari.upchaar.entity.BaseEntity;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(
    name = "patient_medications",
    indexes = {
        @Index(name = "idx_patient_medications_patient_id", columnList = "fk_patient_id"),
        @Index(name = "idx_patient_medications_active", columnList = "is_active"),
    }
)
@FieldDefaults(level = AccessLevel.PRIVATE)
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class PatientMedication extends BaseEntity {

    @Column(nullable = false)
    String medicineName;

    String dosage;
    String frequency;

    @Column(nullable = false)
    Boolean isActive = true;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    MedicalDataSource source;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fk_patient_id", nullable = false, referencedColumnName = "id")
    Patient patient;
}
