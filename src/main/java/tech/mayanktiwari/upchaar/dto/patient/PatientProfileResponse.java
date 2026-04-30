package tech.mayanktiwari.upchaar.dto.patient;

import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import java.time.LocalDate;
import java.util.List;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;
import tech.mayanktiwari.upchaar.common.constants.ActivityLevel;
import tech.mayanktiwari.upchaar.common.constants.BloodGroup;
import tech.mayanktiwari.upchaar.common.constants.Gender;
import tech.mayanktiwari.upchaar.common.constants.MedicalDataSource;
import tech.mayanktiwari.upchaar.common.constants.Severity;
import tech.mayanktiwari.upchaar.common.constants.SubstanceUseFrequency;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
@JsonNaming(value = PropertyNamingStrategies.SnakeCaseStrategy.class)
public class PatientProfileResponse {

    String id;
    String email;

    String fullName;
    LocalDate dateOfBirth;
    String phone;
    String state;
    String city;

    BloodGroup bloodGroup;
    Gender gender;

    PatientLifeStyleResponse lifeStyle;
    List<PatientAllergyResponse> allergies;
    List<PatientMedicationResponse> medications;
    List<PatientSurgeryResponse> surgeries;
    List<PatientChronicConditionResponse> chronicConditions;

    @Data
    @Builder
    @FieldDefaults(level = AccessLevel.PRIVATE)
    @JsonNaming(value = PropertyNamingStrategies.SnakeCaseStrategy.class)
    public static class PatientLifeStyleResponse {

        SubstanceUseFrequency alcoholStatus;
        SubstanceUseFrequency smokingStatus;
        ActivityLevel activityStatus;
    }

    @Data
    @Builder
    @FieldDefaults(level = AccessLevel.PRIVATE)
    @JsonNaming(value = PropertyNamingStrategies.SnakeCaseStrategy.class)
    public static class PatientAllergyResponse {

        String allergenName;
        Severity severity;
        String notes;
    }

    @Data
    @Builder
    @FieldDefaults(level = AccessLevel.PRIVATE)
    @JsonNaming(value = PropertyNamingStrategies.SnakeCaseStrategy.class)
    public static class PatientMedicationResponse {

        String medicineName;
        String dosage;
        String frequency;
        Boolean isActive;
        MedicalDataSource source;
    }

    @Data
    @Builder
    @FieldDefaults(level = AccessLevel.PRIVATE)
    @JsonNaming(value = PropertyNamingStrategies.SnakeCaseStrategy.class)
    public static class PatientSurgeryResponse {

        String procedureName;
        Integer year;
        MedicalDataSource source;
        String notes;
    }

    @Data
    @Builder
    @FieldDefaults(level = AccessLevel.PRIVATE)
    @JsonNaming(value = PropertyNamingStrategies.SnakeCaseStrategy.class)
    public static class PatientChronicConditionResponse {

        String conditionName;
        Severity severity;
        MedicalDataSource source;
    }
}
