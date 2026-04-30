package tech.mayanktiwari.upchaar.entity.doctor;

import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import tech.mayanktiwari.upchaar.common.constants.Gender;
import tech.mayanktiwari.upchaar.entity.BaseEntity;
import tech.mayanktiwari.upchaar.entity.User;
import tech.mayanktiwari.upchaar.entity.hospital.Hospital;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(
    name = "doctors",
    indexes = {
        @Index(name = "idx_doctor_user_id", columnList = "fk_user_id"),
        @Index(name = "idx_doctor_hospital_id", columnList = "fk_hospital_id"),
        @Index(name = "idx_doctor_approved", columnList = "is_approved"),
    }
)
@FieldDefaults(level = AccessLevel.PRIVATE)
@JsonNaming(value = PropertyNamingStrategies.SnakeCaseStrategy.class)
public class Doctor extends BaseEntity {

    @Column(nullable = false)
    String fullName;

    @Column(nullable = false)
    String specialisation;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    Gender gender;

    String licenseNumber;

    @Builder.Default
    @Column(nullable = false)
    Boolean isApproved = false;

    @OneToOne
    @JoinColumn(name = "fk_user_id", nullable = false, referencedColumnName = "id")
    User user;

    @ManyToOne
    @JoinColumn(name = "fk_hospital_id", nullable = false, referencedColumnName = "id")
    Hospital hospital;
}
