package application;

import java.util.Scanner;

import domain.Combatant;
import domain.Player;
import pattern.behavioral.command.AttackCommand;
import pattern.behavioral.command.Command;
import pattern.behavioral.command.EquipCommand;
import pattern.behavioral.command.StatusCommand;
import pattern.behavioral.strategy.AttackStrategy;
import pattern.behavioral.strategy.MagicStrategy;
import pattern.behavioral.strategy.MeleeStrategy;
import pattern.creational.AncientGolemFactory;
import pattern.creational.CombatantBuilder;
import pattern.creational.GoblinShamanFactory;
import pattern.creational.MonsterFactory;
import ui.ConsoleLogger;

public class GameEngine {
    private final GameState state;
    private final Scanner scanner;
    private final ConsoleLogger logger;

    public GameEngine() {
        this.scanner = new Scanner(System.in);
        this.logger = new ConsoleLogger();

        // --- Builder Pattern ---
        Player player = new CombatantBuilder("Held")
                .withHealth(100)
                .withAttack(15)
                .withDefense(5)
                .buildPlayer();
        player.addObserver(logger);

        this.state = new GameState(player, null);
    }

    public void start() {
        try {
            runGame();
        } finally {
            scanner.close();
        }
    }

    private void runGame() {
        System.out.println("Willkommen im Dungeon! Du betrittst den Kerker...");

        // --- Factory Method Pattern ---
        MonsterFactory[] waves = {new AncientGolemFactory(), new GoblinShamanFactory()};
        String[] waveNames = {"Uralter Golem", "Goblin-Schamane"};
        AttackStrategy[] enemyStrategies = {new MeleeStrategy(), new MagicStrategy()};

        for (int i = 0; i < waves.length; i++) {
            Combatant enemy = waves[i].createMonster(waveNames[i]);
            enemy.addObserver(logger);
            state.setEnemy(enemy);

            System.out.println("\n=== Welle " + (i + 1) + ": " + enemy.getName() + " erscheint! ===");

            if (runCombatRound(enemyStrategies[i])) {
                System.out.println("Du fliehst aus dem Dungeon.");
                return;
            }
            if (!state.getPlayer().isAlive()) {
                System.out.println("\nGAME OVER. Du bist gestorben.");
                return;
            }
            System.out.println("\n--- " + enemy.getName() + " besiegt! ---");
        }
        System.out.println("\nGLÜCKWUNSCH! Du hast alle Gegner besiegt.");
    }

    private boolean runCombatRound(AttackStrategy enemyStrategy) {
        while (state.getPlayer().isAlive() && state.getEnemy().isAlive()) {
            System.out.print("\nAktion [attack/equip/status/quit]: > ");
            if (!scanner.hasNextLine()) return true;          // EOF
            String input = scanner.nextLine().trim().toLowerCase();

            if (input.equals("quit")) return true;

            Command command = getCommandForInput(input);
            if (command == null) {
                System.out.println("Unbekannter Befehl.");
                continue;                                      // kostet keinen Zug
            }
            command.execute();

            if (command.consumesTurn()
                    && state.getEnemy().isAlive() && state.getPlayer().isAlive()) {
                System.out.println("\n--- Gegner ist am Zug ---");
                enemyStrategy.executeAttack(state.getEnemy(), state.getPlayer());
            }
        }
        return false;
    }

    private Command getCommandForInput(String input) {
        return switch (input) {
            case "attack" -> new AttackCommand(state);
            case "equip" -> new EquipCommand(state);
            case "status" -> new StatusCommand(state);
            default -> null;
        };
    }
}