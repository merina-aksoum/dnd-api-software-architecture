package Lobby.domain.exception;

import Lobby.domain.LobbyId;

public class NotHostException extends LobbyException {
    public NotHostException(String playerId, LobbyId lobbyId) {
        super("NOT_HOST", "Le joueur " + playerId + " n'est pas l'hôte du lobby " + lobbyId.value() + ".");
    }
}
