package game;

import game.api.GameExceptionMapper;
import game.api.GameResource;
import game.api.GameResponseMapper;
import game.appli.GameOutputMapper;
import game.appli.GetGameUseCase;
import game.domain.GameRepository;
import game.infra.InMemoryGameRepository;
import org.glassfish.jersey.server.ResourceConfig;

public class GameInstaller {
    private final GameRepository gameRepository = new InMemoryGameRepository();

    public GameRepository gameRepository() {
        return gameRepository;
    }

    public void install(ResourceConfig resourceConfig) {
        GetGameUseCase getGameUseCase =
                new GetGameUseCase(gameRepository, new GameOutputMapper());
        resourceConfig.register(new GameResource(getGameUseCase, new GameResponseMapper()));
        resourceConfig.register(new GameExceptionMapper());
    }
}
