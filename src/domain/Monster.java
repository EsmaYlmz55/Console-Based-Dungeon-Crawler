package domain;

public class Monster extends AbstractCombatant {
    public Monster(String name, int maxHp, int attack, int defense) {
        super(name, maxHp, attack, defense);
    }

    @Override
    protected String label() {
        return "(Monster)";
    }

    @Override
    protected String deathMessage() {
        return "wurde besiegt!";
    }
}