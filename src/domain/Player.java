package domain;

public class Player extends AbstractCombatant {
    public Player(String name, int maxHp, int attack, int defense) {
        super(name, maxHp, attack, defense);
    }

    @Override
    protected String label() {
        return "(Spieler)";
    }

    @Override
    protected String deathMessage() {
        return "ist gestorben!";
    }
}