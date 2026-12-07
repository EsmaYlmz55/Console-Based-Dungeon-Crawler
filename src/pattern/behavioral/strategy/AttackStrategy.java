package pattern.behavioral.strategy;


import domain.Combatant;

public interface AttackStrategy {
    void executeAttack(Combatant attacker, Combatant target);
}