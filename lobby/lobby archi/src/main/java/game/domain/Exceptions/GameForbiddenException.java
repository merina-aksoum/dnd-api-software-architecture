package game.domain.Exceptions;

public class GameForbiddenException extends GameException{
    public GameForbiddenException(String playerId) {
        super("FORBIDDEN", "Player " + playerId + " has no hero in this game");
    }

}
