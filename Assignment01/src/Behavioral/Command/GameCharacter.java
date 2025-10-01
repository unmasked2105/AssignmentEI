package Behavioral.Command;

public class GameCharacter {
    private String name;

    public GameCharacter(String name) {
        this.name = name;
    }

    public void moveLeft() {
        System.out.println(name + " moves LEFT");
    }

    public void moveRight() {
        System.out.println(name + " moves RIGHT");
    }

    public void jump() {
        System.out.println(name + " JUMPS");
    }

    public void shoot() {
        System.out.println(name + " SHOOTS");
    }

    public void stand() {
        System.out.println(name + " stands still");
    }
}