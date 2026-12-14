package Lobby.domain.exception;
import Lobby.domain.LobbyId;

public class LobbyNotFoundException extends LobbyException {
    public LobbyNotFoundException(LobbyId lobbyId) {
        super("LOBBY_NOT_FOUND", "Ce " + lobbyId + " n'existe pas.");
    }
}
