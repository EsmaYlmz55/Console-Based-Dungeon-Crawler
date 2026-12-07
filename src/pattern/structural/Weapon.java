package pattern.structural;


import domain.Combatant;

public class Weapon extends EquipmentDecorator {
    private final String weaponName;
    private final int bonusAttack;

    public Weapon(Combatant decoratedCombatant, String weaponName, int bonusAttack) {
        super(decoratedCombatant);
        this.weaponName = weaponName;
        this.bonusAttack = bonusAttack;
    }

    @Override
    public int getAttackPower() {
        return super.getAttackPower() + bonusAttack;
    }

    @Override
    public String getName() {
        return super.getName() + " [mit " + weaponName + "]";
    }
}