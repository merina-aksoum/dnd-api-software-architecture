package main.hero.domain.exceptions;

public class NameAlreadyTakenException extends RuntimeException {
    public NameAlreadyTakenException(String name) {
        super("The name " + name + " is already taken.");
    }
}
