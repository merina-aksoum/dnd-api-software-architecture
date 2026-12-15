package game.domain.Exceptions;

public class GameNotFoundException extends GameException {
    public GameNotFoundException(String gameId) {
        super("GAME_NOT_FOUND", "Game " + gameId + " not found");
    }
}