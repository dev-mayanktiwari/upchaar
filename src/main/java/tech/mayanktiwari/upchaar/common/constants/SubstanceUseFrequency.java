package tech.mayanktiwari.upchaar.common.constants;


public enum SubstanceUseFrequency {
    NEVER,
    FORMER,
    OCCASIONAL,
    REGULAR;

    public static SubstanceUseFrequency fromString(String freq) {
        return SubstanceUseFrequency.valueOf(freq.toUpperCase());
    }
}
