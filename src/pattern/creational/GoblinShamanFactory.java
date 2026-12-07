package pattern.creational;

import domain.Combatant;

public class GoblinShamanFactory implements MonsterFactory {
    @Override
    public Combatant createMonster(String name) {
        return new CombatantBuilder(name)
                .withHealth(60)
                .withAttack(8)
                .withDefense(1)
                .buildMonster();
    }
}