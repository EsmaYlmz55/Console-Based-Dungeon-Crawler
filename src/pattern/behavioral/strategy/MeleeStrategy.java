package pattern.behavioral.strategy;

import domain.Combatant;

public class MeleeStrategy implements AttackStrategy {
    @Override
    public void executeAttack(Combatant attacker, Combatant target) {
        System.out.println(attacker.getName() + " greift " + target.getName() + " im Nahkampf an!");
        target.takeDamage(attacker.getAttackPower());
    }
}