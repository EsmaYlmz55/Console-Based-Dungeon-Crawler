package application;

import domain.Combatant;

public class GameState {
    private Combatant player;
    private Combatant enemy;

    public GameState(Combatant player, Combatant enemy) {
        this.player = player;
        this.enemy = enemy;
    }

    public Combatant getPlayer() {
        return player;
    }

    public void setPlayer(Combatant player) {
        this.player = player;
    }

    public Combatant getEnemy() {
        return enemy;
    }

    public void setEnemy(Combatant enemy) {
        this.enemy = enemy;
    }
}