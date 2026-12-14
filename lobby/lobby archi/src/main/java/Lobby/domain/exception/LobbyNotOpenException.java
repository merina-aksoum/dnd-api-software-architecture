package Lobby.domain.exception;

import Lobby.domain.LobbyId;

public class LobbyNotOpenException extends LobbyException {

    public LobbyNotOpenException(LobbyId message) {
        super("LOBBY_NOT_OPEN", "Lobby is not open, please try again later.");
    }
}
