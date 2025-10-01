package Behavioral.Command;

public class MoveLeftCommand implements Command {
    private GameCharacter character;

    public MoveLeftCommand(GameCharacter character) {
        this.character = character;
    }

    @Override
    public void execute() {
        character.moveLeft();
    }

    @Override
    public void undo() {
        character.moveRight(); // undo move left by moving right
    }
}