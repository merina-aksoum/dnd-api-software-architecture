package Lobby.domain.exception;

import Lobby.domain.LobbyId;

public class AlreadyMemberException extends LobbyException {
    public AlreadyMemberException(String playerId, LobbyId lobbyId) {
        super("Le joueur " + playerId + " est déjà membre du lobby " + lobbyId.value() + ".");
    }

    @Override
    public String errorCode() {
        return "ALREADY_MEMBER";
    }
}
