package pattern.creational;

import domain.Monster;
import domain.Player;

public class CombatantBuilder {
    private final String name;
    private int maxHealthPoints;
    private int attackPower;
    private int defense;

    public CombatantBuilder(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name required");
        this.name = name;
    }

    public CombatantBuilder withHealth(int hp) {
        this.maxHealthPoints = hp;
        return this;
    }

    public CombatantBuilder withAttack(int attack) {
        this.attackPower = attack;
        return this;
    }

    public CombatantBuilder withDefense(int def) {
        this.defense = def;
        return this;
    }

    private void validate() {
        if (maxHealthPoints <= 0) throw new IllegalStateException("Health must be > 0");
        if (attackPower < 0) throw new IllegalStateException("Attack must be >= 0");
        if (defense < 0) throw new IllegalStateException("Defense must be >= 0");
    }

    public Player buildPlayer() {
        validate();
        return new Player(name, maxHealthPoints, attackPower, defense);
    }

    public Monster buildMonster() {
        validate();
        return new Monster(name, maxHealthPoints, attackPower, defense);
    }
}