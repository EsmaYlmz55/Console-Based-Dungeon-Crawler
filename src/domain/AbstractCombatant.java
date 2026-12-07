package domain;

import java.util.ArrayList;
import java.util.List;

public abstract class AbstractCombatant implements Combatant {
    private final String name;
    private final int maxHealthPoints;
    private final int attackPower;
    private final int defense;
    private final List<GameObserver> observers = new ArrayList<>();
    private int currentHealthPoints;

    protected AbstractCombatant(String name, int maxHp, int attack, int defense) {
        this.name = name;
        this.maxHealthPoints = maxHp;
        this.currentHealthPoints = maxHp;
        this.attackPower = attack;
        this.defense = defense;
    }

    protected abstract String label();          // z. B. "(Spieler)"

    protected abstract String deathMessage();   // z. B. "ist gestorben!"

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getHealthPoints() {
        return currentHealthPoints;
    }

    @Override
    public int getMaxHealthPoints() {
        return maxHealthPoints;
    }

    @Override
    public int getAttackPower() {
        return attackPower;
    }

    @Override
    public int getDefense() {
        return defense;
    }

    @Override
    public boolean isAlive() {
        return currentHealthPoints > 0;
    }

    @Override
    public void addObserver(GameObserver o) {
        observers.add(o);
    }

    @Override
    public int takeDamage(int rawDamage) {
        int actual = Math.max(1, rawDamage - defense);
        currentHealthPoints = Math.max(0, currentHealthPoints - actual);
        notifyObservers(name + " " + label() + " erleidet " + actual + " Schaden. (HP: " + currentHealthPoints + "/" + maxHealthPoints + ")");
        if (!isAlive()) notifyObservers(name + " " + deathMessage());
        return actual;
    }

    private void notifyObservers(String message) {
        for (GameObserver o : observers) o.onEvent(message);
    }
}