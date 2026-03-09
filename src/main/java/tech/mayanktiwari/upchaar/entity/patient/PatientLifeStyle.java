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
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import tech.mayanktiwari.upchaar.common.constants.ActivityLevel;
import tech.mayanktiwari.upchaar.common.constants.SubstanceUseFrequency;
import tech.mayanktiwari.upchaar.entity.BaseEntity;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(
        name = "patient_life_styles"
)
@FieldDefaults(level = AccessLevel.PRIVATE)
@JsonNaming(value = PropertyNamingStrategies.SnakeCaseStrategy.class)
public class PatientLifeStyle extends BaseEntity {

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    SubstanceUseFrequency alcoholStatus;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    SubstanceUseFrequency smokingStatus;

    @Column
    @Enumerated(EnumType.STRING)
    ActivityLevel activityStatus;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fk_patient_id", nullable = false, referencedColumnName = "id")
    Patient patient;

}
