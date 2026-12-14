package main.hero.domain.exceptions;

public class InvalidNameFormatException extends InvalidNameException {
    public InvalidNameFormatException() {
        super("The name should only contain letters and spaces.");
    }
}
