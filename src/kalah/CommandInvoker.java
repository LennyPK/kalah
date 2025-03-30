package kalah;

import java.util.Stack;

/**
 * CommandInvoker manages the execution of game commands and provides undo functionality.
 */
public class CommandInvoker {
    private final Stack<Command> commandHistory;

    /**
     * Creates a new CommandInvoker.
     */
    public CommandInvoker() {
        this.commandHistory = new Stack<>();
    }

    /**
     * Executes a command and adds it to the history.
     * @param command the command to execute
     * @return {@code true} if the turn ends after this command, {@code false} if an extra turn is granted
     */
    public boolean executeCommand(Command command) {
        boolean turnEnds = command.execute();
        commandHistory.push(command);
        return turnEnds;
    }

    /**
     * Undoes the last executed command.
     */
    public void undoLastCommand() {
        if (!commandHistory.isEmpty()) {
            Command command = commandHistory.pop();
            command.undo();
        }
    }

    /**
     * Clears the command history.
     */
    public void clearHistory() {
        commandHistory.clear();
    }
} 