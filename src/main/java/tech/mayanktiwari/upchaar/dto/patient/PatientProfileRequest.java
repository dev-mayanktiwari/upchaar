package tech.mayanktiwari.upchaar.dto.patient;

import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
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

import java.time.LocalDate;
import java.util.List;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class PatientProfileRequest {

    @Valid
    PersonalInfoRequest personalInfoRequest;

    @Valid
    LifestyleRequest lifestyleRequest;

    @Valid
    MedicalHistoryRecord medicalHistoryRecord;

    @Data
    @Builder
    @FieldDefaults(level = AccessLevel.PRIVATE)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public static class PersonalInfoRequest {

        @NotBlank(message = "Full name is required")
        @Size(max = 100, message = "Full name cannot exceed 100 characters")
        String fullName;

        @NotNull(message = "Date of birth is required")
        @Past(message = "Date of birth must be in the past")
        LocalDate dateOfBirth;

        @NotNull(message = "Gender is required")
        Gender gender;

        @NotNull(message = "Blood group is required")
        BloodGroup bloodGroup;

        @NotBlank(message = "State is required")
        String state;

        @NotBlank(message = "City is required")
        String city;

        @NotBlank(message = "Phone number is required")
        @Size(max = 10, message = "Phone number cannot exceed 10 characters")
        @Pattern(regexp = "^[6-9]\\d{9}$", message = "Invalid phone number")
        String phone;
    }

    @Data
    @Builder
    @FieldDefaults(level = AccessLevel.PRIVATE)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public static class LifestyleRequest {

        @NotNull(message = "Smoking status is required")
        SubstanceUseFrequency smokingStatus;

        @NotNull(message = "Alcohol status is required")
        SubstanceUseFrequency alcoholStatus;

        @NotNull(message = "Activity level is required")
        ActivityLevel activityLevel;
    }

    @Data
    @Builder
    @FieldDefaults(level = AccessLevel.PRIVATE)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public static class MedicalHistoryRecord {

        @Valid
        List<AllergyRequest> allergies;

        @Valid
        List<MedicationRequest> medications;

        @Valid
        List<SurgeryRequest> surgeries;

        @Valid
        List<PatientChronicCondition> chronicConditions;
    }

    @Data
    @Builder
    @FieldDefaults(level = AccessLevel.PRIVATE)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public static class AllergyRequest {

        @NotBlank(message = "Allergen name is required")
        @Size(max = 100)
        String allergenName;

        @NotNull(message = "Severity is required")
        Severity severity;

        @Size(max = 500)
        String notes;
    }

    @Data
    @Builder
    @FieldDefaults(level = AccessLevel.PRIVATE)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public static class MedicationRequest {

        @NotBlank(message = "Medicine name is required")
        @Size(max = 100)
        String medicinName;

        @NotBlank(message = "Dosage is required")
        String dosage;

        @NotBlank(message = "Frequency is required")
        String frequency;

        @NotNull(message = "Active status is required")
        Boolean isActive;

        @NotNull(message = "Source is required")
        MedicalDataSource source;
    }

    @Data
    @Builder
    @FieldDefaults(level = AccessLevel.PRIVATE)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public static class SurgeryRequest {

        @NotBlank(message = "Procedure name is required")
        String procedureName;

        @NotNull(message = "Year is required")
        Integer year;

        @NotNull(message = "Source is required")
        MedicalDataSource source;
    }

    public static class PatientChronicCondition {

        @NotBlank(message = "Condition name is required")
        String conditionName;

        @NotNull(message = "Source is required")
        MedicalDataSource source;

        @NotNull(message = "Severity is required")
        Severity severity;
    }
}
