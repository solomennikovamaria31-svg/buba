package org.example;

public class InvalidDataException extends Exception {

    private final int lineNumber;
    private final String rawLine;

    public InvalidDataException(String message, int lineNumber, String rawLine) {
        super(message + " (строка " + lineNumber + ": \"" + rawLine + "\")");
        this.lineNumber = lineNumber;
        this.rawLine = rawLine;
    }

    public int getLineNumber() {
        return lineNumber;
    }

    public String getRawLine() {
        return rawLine;
    }
}