package Behavioral.Command;

import java.util.Stack;

public class GameController {
    private Command[] buttonCommands;
    private Stack<Command> commandHistory;

    public GameController(int buttons) {
        buttonCommands = new Command[buttons];
        commandHistory = new Stack<>();
    }

    public void setCommand(int button, Command command) {
        buttonCommands[button] = command;
    }

    public void pressButton(int button) {
        if (buttonCommands[button] != null) {
            buttonCommands[button].execute();
            commandHistory.push(buttonCommands[button]);
        }
    }

    public void pressUndo() {
        if (!commandHistory.isEmpty()) {
            Command lastCommand = commandHistory.pop();
            lastCommand.undo();
        }
    }
}