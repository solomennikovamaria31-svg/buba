package org.example;

public enum WagonType {
    FIRST(1),
    SECOND(2),
    THIRD(3);

    private final int code;

    WagonType(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }
}