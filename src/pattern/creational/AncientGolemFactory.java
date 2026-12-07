package pattern.creational;

import domain.Combatant;
import pattern.structural.LegacyMonsterAdapter;
import pattern.structural.LegacyMonsterSystem;

/**
 * Konkrete Factory: erzeugt einen "Uralten Golem", indem sie ein
 * Legacy-Monster-System über einen Adapter an die Combatant-Schnittstelle
 * anbindet. Der Client sieht nur einen {@link Combatant}.
 */
public class AncientGolemFactory implements MonsterFactory {
    @Override
    public Combatant createMonster(String name) {
        LegacyMonsterSystem legacy = new LegacyMonsterSystem(name, 60, 8);
        return new LegacyMonsterAdapter(legacy);
    }
}