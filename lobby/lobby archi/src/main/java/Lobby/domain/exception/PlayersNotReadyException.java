package Lobby.domain.exception;

public class PlayersNotReadyException extends LobbyException {

    public PlayersNotReadyException(String playerId) {
        super("PLAYERS_NOT_READY", "Le joueur " + playerId + " n'a pas encore sélectionné de héros.");
    }
}
