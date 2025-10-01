package Behavioral.Command;

public class MoveRightCommand implements Command {
    private GameCharacter character;

    public MoveRightCommand(GameCharacter character) {
        this.character = character;
    }

    @Override
    public void execute() {
        character.moveRight();
    }

    @Override
    public void undo() {
        character.moveLeft(); // undo move right
    }
}