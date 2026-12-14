package lobby.domain.exception;

import lobby.domain.LobbyId;

public class LobbyNotFoundException extends LobbyException {
    public LobbyNotFoundException(LobbyId lobbyId) {
        super("Ce " + lobbyId + " n'existe pas.");
    }
}
