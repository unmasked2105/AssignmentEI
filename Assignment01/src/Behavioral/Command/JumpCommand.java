package Behavioral.Command;

public class JumpCommand implements Command {
    private GameCharacter character;

    public JumpCommand(GameCharacter character) {
        this.character = character;
    }

    @Override
    public void execute() {
        character.jump();
    }

    @Override
    public void undo() {
        character.stand(); // undo jump by standing
    }
}