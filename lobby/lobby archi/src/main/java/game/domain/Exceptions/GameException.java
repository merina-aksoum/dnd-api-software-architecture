package game.domain.Exceptions;

public abstract class GameException extends RuntimeException {
    private final String errorCode;

    public GameException(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    public String errorCode() {
        return errorCode;
    }
}