package pattern.structural;

import java.util.ArrayList;
import java.util.List;

import domain.Combatant;
import domain.GameObserver;

/**
 * Adapter Pattern: macht ein {@link LegacyMonsterSystem} zu einem
 * {@link Combatant}, ohne das Legacy-System zu ändern.
 * Der restliche Spielcode (GameEngine, Commands, Strategies) sieht nur
 * {@link Combatant} und weiß nichts von der Legacy-API.
 */
public class LegacyMonsterAdapter implements Combatant {
    private static final int LEGACY_FLAT_REDUCTION = 1; // entspricht LegacyMonsterSystem.receiveStrike
    private final LegacyMonsterSystem legacy;
    private final List<GameObserver> observers = new ArrayList<>();
    private int currentHealthPoints;

    public LegacyMonsterAdapter(LegacyMonsterSystem legacy) {
        this.legacy = legacy;
        this.currentHealthPoints = legacy.hitPoints();
    }

    @Override
    public int getDefense() {
        return LEGACY_FLAT_REDUCTION;
    }

    @Override
    public String getName() {
        return legacy.title();
    }

    @Override
    public int getHealthPoints() {
        return currentHealthPoints;
    }

    @Override
    public int getMaxHealthPoints() {
        return legacy.hitPoints();
    }

    @Override
    public int getAttackPower() {
        return legacy.strength();
    }

    @Override
    public boolean isAlive() {
        return currentHealthPoints > 0;
    }

    @Override
    public int takeDamage(int rawDamage) {
        int actual = legacy.receiveStrike(rawDamage);
        currentHealthPoints = Math.max(0, currentHealthPoints - actual);

        notifyObservers(legacy.title() + " (Legacy-Adapted) erleidet " + actual + " Schaden. (HP: " + currentHealthPoints + "/" + getMaxHealthPoints() + ")");

        if (!isAlive()) {
            notifyObservers(legacy.title() + " wurde besiegt!");
        }
        return actual;
    }

    @Override
    public void addObserver(GameObserver observer) {
        observers.add(observer);
    }

    private void notifyObservers(String message) {
        for (GameObserver o : observers) o.onEvent(message);
    }
}