package Lobby.domain.exception;

public class InvalidCapacityException extends LobbyException {
    public InvalidCapacityException(int value) {
        super("Capacité invalide : " + value + " (doit être entre 1 et 4).");
    }

    @Override
    public String errorCode() {
        return "INVALID_CAPACITY";
    }
}
