package pattern.structural;

/**
 * Simuliert eine alte / externe Monster-API mit einem Interface, das
 * NICHT zu {@code domain.Combatant} passt (andere Methodennamen,
 * flache Schadensreduktion, eigener Lebenspunkte-Zustand).
 * Dies ist genau die Situation, für die das Adapter-Pattern gedacht ist.
 */
public record LegacyMonsterSystem(String title, int hitPoints, int strength) {

    /**
     * Legacy-Logik: flache Reduktion um 1, Rückgabe des tatsächlichen Schadens.
     */
    public int receiveStrike(int incoming) {
        return Math.max(1, incoming - 1);
    }
}