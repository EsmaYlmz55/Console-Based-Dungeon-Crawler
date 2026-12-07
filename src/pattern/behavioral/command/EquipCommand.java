package pattern.behavioral.command;

import application.GameState;
import pattern.structural.Weapon;

public class EquipCommand implements Command {
    private final GameState state;

    public EquipCommand(GameState state) {
        this.state = state;
    }

    @Override
    public void execute() {
        System.out.println("Du rüstest ein schartiges Kurzschwert aus (+5 Angriff).");
        // Decorator Pattern in Aktion!
        state.setPlayer(new Weapon(state.getPlayer(), "Kurzschwert", 5));
    }
}