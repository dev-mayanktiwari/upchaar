package tech.mayanktiwari.upchaar.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tech.mayanktiwari.upchaar.dto.patient.PatientProfileResponse;
import tech.mayanktiwari.upchaar.entity.patient.*;

@Mapper(componentModel = "spring")
public interface PatientMapper {

    @Mapping(target = "id",
            expression = "java(patient.getId().toString())")
    @Mapping(target = "email",
            source = "user.email")
    @Mapping(target = "lifeStyle",
            source = "patientLifeStyle")
    @Mapping(target = "medications",
            source = "currentMedications")
    PatientProfileResponse toResponse(Patient patient);

    PatientProfileResponse.PatientLifeStyleResponse toLifestyleResponse(
            PatientLifeStyle lifeStyle);

    PatientProfileResponse.PatientAllergyResponse toAllergyResponse(
            PatientAllergy allergy);

    PatientProfileResponse.PatientMedicationResponse toMedicationResponse(
            PatientMedication medication);

    PatientProfileResponse.PatientSurgeryResponse toSurgeryResponse(
            PatientSurgery surgery);

    PatientProfileResponse.PatientChronicConditionResponse toChronicConditionResponse(
            PatientChronicCondition condition);
}