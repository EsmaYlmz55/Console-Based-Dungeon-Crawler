package pattern.creational;

import domain.Combatant;

/**
 * Factory Method Pattern:
 * Definiert die Schnittstelle zum Erzeugen von Monstern.
 * Konkrete Factories entscheiden, welcher Gegnertyp entsteht und wie er
 * aufgebaut wird (z. B. via Builder oder via Adapter um ein Legacy-System).
 */
public interface MonsterFactory {
    Combatant createMonster(String name);
}