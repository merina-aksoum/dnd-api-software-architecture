package Lobby.domain.exception;

import Lobby.domain.LobbyId;

public class GameAlreadyStartedException extends LobbyException {
    public GameAlreadyStartedException(LobbyId lobbyId) {
        super("La partie du lobby " + lobbyId.value() + " est déjà lancée.");
    }

    @Override
    public String errorCode() {
        return "GAME_ALREADY_STARTED";
    }
}
