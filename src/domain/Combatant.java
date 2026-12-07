package domain;

public interface Combatant {
    String getName();

    int getHealthPoints();

    int getMaxHealthPoints();

    int getAttackPower();

    int getDefense();

    int takeDamage(int rawDamage);

    boolean isAlive();

    void addObserver(GameObserver observer);
}