package Lobby.domain.exception;

import Lobby.domain.LobbyId;

public class LobbyNotFoundException extends LobbyException {
    public LobbyNotFoundException(LobbyId lobbyId) {
        super("Le lobby " + lobbyId.value() + " n'existe pas.");
    }

    @Override
    public String errorCode() {
        return "LOBBY_NOT_FOUND";
    }
}
