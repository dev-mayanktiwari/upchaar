package tech.mayanktiwari.upchaar.entity.patient;

import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import tech.mayanktiwari.upchaar.common.constants.ActivityLevel;
import tech.mayanktiwari.upchaar.common.constants.BloodGroup;
import tech.mayanktiwari.upchaar.common.constants.Gender;
import tech.mayanktiwari.upchaar.common.constants.SubstanceUseFrequency;
import tech.mayanktiwari.upchaar.entity.BaseEntity;
import tech.mayanktiwari.upchaar.entity.User;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "patients", indexes = { @Index(name = "idx_patient_user_id", columnList = "fk_user_id") })
@FieldDefaults(level = AccessLevel.PRIVATE)
@JsonNaming(value = PropertyNamingStrategies.SnakeCaseStrategy.class)
public class Patient extends BaseEntity {

    @Column(nullable = false)
    String fullName;

    @Column(nullable = false)
    LocalDate dateOfBirth;

    @Column(nullable = false)
    String phone;

    @Column(nullable = false)
    String state;

    @Column(nullable = false)
    String city;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    BloodGroup bloodGroup;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    Gender gender;

    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL, orphanRemoval = true)
    List<PatientAllergy> allergies = new ArrayList<>();

    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PatientMedication> currentMedications = new ArrayList<>();

    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PatientSurgery> surgeries = new ArrayList<>();

    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PatientChronicCondition> chronicConditions = new ArrayList<>();

    @OneToOne(mappedBy = "patient", cascade = CascadeType.ALL, orphanRemoval = true)
    private PatientLifeStyle patientLifeStyle;

    @OneToOne
    @JoinColumn(name = "fk_user_id", nullable = false, referencedColumnName = "id")
    User user;
}
