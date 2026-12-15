package game.appli;

import java.util.Optional;

import game.domain.Game;
import game.domain.GameId;
import game.domain.GameRepository;
import game.domain.Exceptions.GameNotFoundException;

public class GetGameUseCase {
    private final GameRepository gameRepository;
    private final GameOutputMapper outputMapper;

    public GetGameUseCase(GameRepository gameRepository, GameOutputMapper outMapper) {
        this.gameRepository = gameRepository;
        this.outputMapper = outMapper;
    }

    public GameOutput execute(GetGameQuery query) {
        Optional<Game> found = gameRepository.findById(new GameId(query.gameId()));
        if (found.isEmpty()) {
            throw new GameNotFoundException(query.gameId());
        }
        Game game = found.get();
        game.ensurePlayerInGame(query.playerId());
        return outputMapper.toOutput(game);
    }
}
