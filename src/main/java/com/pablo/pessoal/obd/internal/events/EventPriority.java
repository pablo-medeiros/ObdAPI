package com.pablo.pessoal.obd.internal.events;

public enum EventPriority {

    LOW(3),
    NORMAL(2),
    HIGH(1);

    private final int height;

    EventPriority(int height) {
        this.height = height;
    }

    public int getHeight() {
        return height;
    }
}
