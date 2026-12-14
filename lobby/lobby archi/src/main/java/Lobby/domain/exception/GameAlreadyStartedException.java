package Lobby.domain.exception;

import Lobby.domain.LobbyId;

public class GameAlreadyStartedException extends LobbyException{

    public GameAlreadyStartedException(LobbyId lobbyId) {
         super("GAME_ALREADY_STARTED", "La partie du lobby " + lobbyId.value() + " est déjà lancée.");
    }
}
