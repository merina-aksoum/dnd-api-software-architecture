package lobby.domain.exception;

public class InvalidCapacityException extends LobbyException {
    public InvalidCapacityException(int maximum) {
        super("Capacité du lobby ne doit pas dépasser " + maximum);
    }
}
