package player;

import player.api.*;
import org.glassfish.jersey.server.ResourceConfig;
import player.application.PlayerOutputMapper;
import player.application.CreatePlayerUseCase;
import player.application.GetPlayerUseCase;
import player.application.GetPlayersUseCase;
import player.domain.PlayerFactory;
import player.domain.PlayerRepository;
import player.infra.InMemoryPlayerRepository;
import player.infra.PlayerPersistenceMapper;

public class PlayerInstaller {
    private final PlayerRepository playerRepository;
    private final PlayerOutputMapper outputMapper;
    private final GetPlayerUseCase getPlayerUseCase;
    private final GetPlayersUseCase getPlayersUseCase;

    public PlayerInstaller() {
        this.playerRepository = new InMemoryPlayerRepository(new PlayerPersistenceMapper());
        this.outputMapper = new PlayerOutputMapper();
        this.getPlayerUseCase = new GetPlayerUseCase(playerRepository, outputMapper);
        this.getPlayersUseCase = new GetPlayersUseCase(playerRepository, outputMapper);
    }

    public GetPlayerUseCase getPlayerUseCase() {
        return getPlayerUseCase;
    }

    public GetPlayersUseCase getPlayersUseCase() {
        return getPlayersUseCase;
    }

    public void install(ResourceConfig resourceConfig) {
        CreatePlayerUseCase createPlayerUseCase = new CreatePlayerUseCase(
                new PlayerFactory(), playerRepository, outputMapper);

        resourceConfig.register(
                new PlayerResource(
                        createPlayerUseCase,
                        new CreatePlayerRequestMapper(),
                        getPlayerUseCase,
                        new PlayerResponseMapper()));

        resourceConfig.register(new InvalidRequestExceptionMapper());
        resourceConfig.register(new UsernameAlreadyTakenExceptionMapper());
        resourceConfig.register(new EmailAlreadyTakenExceptionMapper());
        resourceConfig.register(new PasswordTooShortExceptionMapper());
        resourceConfig.register(new PlayerNotFoundExceptionMapper());
    }
}