package pattern.behavioral.command;

import application.GameState;
import pattern.behavioral.strategy.AttackStrategy;
import pattern.behavioral.strategy.MeleeStrategy;


public class AttackCommand implements Command {
    private final GameState state;
    private final AttackStrategy strategy;

    public AttackCommand(GameState state) {
        this.state = state;
        this.strategy = new MeleeStrategy(); // Standardangriff
    }

    @Override
    public void execute() {
        if (state.getEnemy() != null && state.getEnemy().isAlive()) {
            strategy.executeAttack(state.getPlayer(), state.getEnemy());
        } else {
            System.out.println("Es gibt kein Ziel zum Angreifen.");
        }
    }
}