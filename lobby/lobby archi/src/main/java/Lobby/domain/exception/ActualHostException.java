package Lobby.domain.exception;

public class ActualHostException extends LobbyException {
    public ActualHostException() {
        super("ACTUAL_HOST", "Vous etes deja le hote du Lobby");
    }
}
