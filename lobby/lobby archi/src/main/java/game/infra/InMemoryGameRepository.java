package game.infra;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import game.domain.Game;
import game.domain.GameId;
import game.domain.GameRepository;

public class InMemoryGameRepository implements GameRepository {
    private final Map<String, Game> games = new HashMap<>();

    @Override
    public void save(Game game) {
        games.put(game.id().value(), game);
    }
    
    @Override
    public Optional<Game> findById(GameId gameId) {
        return Optional.ofNullable(games.get(gameId.value()));
    }
}
