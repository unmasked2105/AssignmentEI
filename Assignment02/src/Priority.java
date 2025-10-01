package com.astronaut.schedule;

public enum Priority {
    LOW,
    MEDIUM,
    HIGH;

    public static Priority fromString(String str) {
        if (str == null) return MEDIUM;
        str = str.trim().toUpperCase();
        if (str.equals("LOW")) return LOW;
        if (str.equals("MEDIUM")) return MEDIUM;
        if (str.equals("HIGH")) return HIGH;
        return MEDIUM;
    }
}
