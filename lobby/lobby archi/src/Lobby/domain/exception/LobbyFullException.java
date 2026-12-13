package Lobby.domain.exception;

import Lobby.domain.LobbyId;

public class LobbyFullException extends LobbyException {
    public LobbyFullException(LobbyId lobbyId) {
        super("Le lobby " + lobbyId.value() + " est plein.");
    }

    @Override
    public String errorCode() {
        return "LOBBY_FULL";
    }
}
