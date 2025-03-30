package kalah;

/**
 * The Command interface defines the outline for all game commands.
 * Each command represents a single game action that can be executed and undone.
 */
public interface Command {
    /**
     * Executes the command's action.
     * @return {@code true} if the turn ends after this command, {@code false} if an extra turn is granted
     */
    boolean execute();

    /**
     * Undoes the command's action, restoring the game state to before the command was executed.
     */
    void undo();
} 