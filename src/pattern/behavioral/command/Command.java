package pattern.behavioral.command;

// Command.java
public interface Command {
    void execute();

    default boolean consumesTurn() {
        return true;
    }
}