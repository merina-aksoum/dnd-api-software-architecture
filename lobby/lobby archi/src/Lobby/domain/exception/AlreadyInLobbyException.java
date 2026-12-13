package Lobby.domain.exception;

import Lobby.domain.LobbyId;

public class AlreadyInLobbyException extends LobbyException {
    public AlreadyInLobbyException(String playerId, LobbyId otherLobbyId) {
        super("Le joueur " + playerId + " est déjà dans le lobby ouvert " + otherLobbyId.value() + ".");
    }

    @Override
    public String errorCode() {
        return "ALREADY_IN_LOBBY";
    }
}
