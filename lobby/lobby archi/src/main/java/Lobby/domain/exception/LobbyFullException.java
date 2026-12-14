package Lobby.domain.exception;

public class LobbyFullException extends LobbyException {
    public LobbyFullException() {
        super("LOBBY_FULL", "The lobby is full");
    }
}
