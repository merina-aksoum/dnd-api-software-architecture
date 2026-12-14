package Lobby.domain.exception;

public abstract class LobbyException extends RuntimeException {
    private final String errorCode;

    public LobbyException(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    public String errorCode() {
        return errorCode;
    }
}
