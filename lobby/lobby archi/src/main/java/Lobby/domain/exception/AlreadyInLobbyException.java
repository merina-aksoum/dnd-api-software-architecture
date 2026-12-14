package Lobby.domain.exception;

import Lobby.domain.LobbyPlayer;

public class AlreadyInLobbyException extends LobbyException {
    public AlreadyInLobbyException(LobbyPlayer player) {
        super("ALREADY_IN_LOBBY", "You are already in the lobby");

    }
}
