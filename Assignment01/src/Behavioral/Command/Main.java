package Behavioral.Command;

public class Main {
    public static void main(String[] args) {
        GameCharacter hero = new GameCharacter("Hero");
        GameController controller = new GameController(4);

        // Commands
        Command moveLeft = new MoveLeftCommand(hero);
        Command moveRight = new MoveRightCommand(hero);
        Command jump = new JumpCommand(hero);
        Command shoot = new ShootCommand(hero);

        // Assign commands to controller buttons
        controller.setCommand(0, moveLeft);
        controller.setCommand(1, moveRight);
        controller.setCommand(2, jump);
        controller.setCommand(3, shoot);

        // Simulate gameplay
        controller.pressButton(0); // Move left
        controller.pressButton(1); // Move right
        controller.pressButton(2); // Jump
        controller.pressButton(3); // Shoot

        // Undo last 3 actions
        controller.pressUndo();
        controller.pressUndo();
        controller.pressUndo();
    }
}
