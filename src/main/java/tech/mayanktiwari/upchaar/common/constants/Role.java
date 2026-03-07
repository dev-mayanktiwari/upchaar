package tech.mayanktiwari.upchaar.common.constants;

public enum Role {
    PATIENT,
    DOCTOR,
    HOSPITAL_ADMIN;

    public static Role fromString(String role) {
        return Role.valueOf(role.toUpperCase());
    }

    public String getAuthority() {
        return "ROLE_" + this.name();
    }
}
