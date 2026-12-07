package pattern.behavioral.command;

import application.GameState;

public class StatusCommand implements Command {
    private final GameState state;

    public StatusCommand(GameState state) {
        this.state = state;
    }

    @Override
    public boolean consumesTurn() {
        return false;
    }

    @Override
    public void execute() {
        System.out.println("--- STATUS ---");
        System.out.println("Name: " + state.getPlayer().getName());
        System.out.println("HP: " + state.getPlayer().getHealthPoints() + "/" + state.getPlayer().getMaxHealthPoints());
        System.out.println("Angriff: " + state.getPlayer().getAttackPower());
        System.out.println("Verteidigung: " + state.getPlayer().getDefense());
        System.out.println("--------------");
    }
}