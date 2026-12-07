package pattern.structural;


import domain.Combatant;
import domain.GameObserver;

public abstract class EquipmentDecorator implements Combatant {
    protected final Combatant decoratedCombatant;

    public EquipmentDecorator(Combatant decoratedCombatant) {
        this.decoratedCombatant = decoratedCombatant;
    }

    @Override
    public String getName() {
        return decoratedCombatant.getName();
    }

    @Override
    public int getHealthPoints() {
        return decoratedCombatant.getHealthPoints();
    }

    @Override
    public int getMaxHealthPoints() {
        return decoratedCombatant.getMaxHealthPoints();
    }

    @Override
    public int getAttackPower() {
        return decoratedCombatant.getAttackPower();
    }

    @Override
    public int getDefense() {
        return decoratedCombatant.getDefense();
    }

    @Override
    public int takeDamage(int rawDamage) {
        return decoratedCombatant.takeDamage(rawDamage);
    }

    @Override
    public boolean isAlive() {
        return decoratedCombatant.isAlive();
    }

    @Override
    public void addObserver(GameObserver observer) {
        decoratedCombatant.addObserver(observer);
    }
}