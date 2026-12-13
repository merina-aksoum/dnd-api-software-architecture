package Lobby.domain.exception;

public abstract class LobbyException extends RuntimeException {

    protected LobbyException(String message) {
        super(message);
    }

    /** Code d'erreur métier renvoyé au client (ex. LOBBY_FULL). */
    public abstract String errorCode();
}
