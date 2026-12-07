package pattern.behavioral.strategy;

import domain.Combatant;

public class MagicStrategy implements AttackStrategy {
    @Override
    public void executeAttack(Combatant attacker, Combatant target) {
        System.out.println(attacker.getName() + " wirkt einen Feuerzauber auf " + target.getName() + "!");
        // Magie ignoriert die Hälfte der Rüstung (simuliert durch doppelten Angriff)
        target.takeDamage(attacker.getAttackPower() * 2);
    }
}