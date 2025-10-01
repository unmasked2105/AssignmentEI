package com.astronaut.schedule;

public class App {
    
    public static void main(String[] args) {
        try {
            ScheduleUI ui = new ScheduleUI();
            ui.start();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
