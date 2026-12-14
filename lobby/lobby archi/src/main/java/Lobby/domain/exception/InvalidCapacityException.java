package Lobby.domain.exception;

public class InvalidCapacityException extends LobbyException {
    public InvalidCapacityException() {
        super("INVALID_CAPACITY", "This lobby is full, please join another lobby or try again later.");

    }
}
