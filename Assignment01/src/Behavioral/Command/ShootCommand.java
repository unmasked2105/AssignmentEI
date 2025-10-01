package Behavioral.Command;

public class ShootCommand implements Command {
    private GameCharacter character;

    public ShootCommand(GameCharacter character) {
        this.character = character;
    }

    @Override
    public void execute() {
        character.shoot();
    }

    @Override
    public void undo() {
        System.out.println(character + " stops shooting"); // or custom undo behavior
    }
}