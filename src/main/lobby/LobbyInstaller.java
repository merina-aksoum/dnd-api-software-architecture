package lobby;

import lobby.api.*;
import lobby.application.*;
import lobby.domain.LobbyFactory;
import lobby.domain.LobbyRepository;
import lobby.domain.PlayerGateway;
import lobby.infra.InMemoryLobbyRepository;
import lobby.infra.InProcessPlayerGateway;
import lobby.infra.LobbyPersistenceMapper;
import player.application.GetPlayerUseCase;
import player.application.GetPlayersUseCase;
import org.glassfish.jersey.server.ResourceConfig;

public class LobbyInstaller {

    private final PlayerGateway playerGateway;
    private final LobbyRepository lobbyRepository;

    public LobbyInstaller(GetPlayersUseCase getPlayersUseCase, GetPlayerUseCase getPlayerUseCase) {
        this.playerGateway = new InProcessPlayerGateway(getPlayersUseCase, getPlayerUseCase);
        this.lobbyRepository = new InMemoryLobbyRepository(new LobbyPersistenceMapper(), playerGateway);
    }

    public void install(ResourceConfig resourceConfig) {

        LobbyOutputMapper lobbyOutputMapper = new LobbyOutputMapper();
        LobbiesOutputMapper lobbiesOutputMapper = new LobbiesOutputMapper();
        LobbyFactory lobbyFactory = new LobbyFactory();

        CreateLobbyUseCase createLobbyUseCase = new CreateLobbyUseCase(lobbyRepository, lobbyFactory,
                lobbyOutputMapper);
        GetLobbyUseCase getLobbyUseCase = new GetLobbyUseCase(lobbyRepository, lobbyOutputMapper);
        GetLobbiesUseCase getLobbiesUseCase = new GetLobbiesUseCase(lobbyRepository, lobbiesOutputMapper);
        JoinLobbyUseCase joinLobbyUseCase = new JoinLobbyUseCase(lobbyRepository, playerGateway, lobbyOutputMapper);
        LeaveLobbyUseCase leaveLobbyUseCase = new LeaveLobbyUseCase(lobbyRepository);

        resourceConfig.register(
                new LobbyResource(
                        createLobbyUseCase,
                        new CreateLobbyRequestMapper(),
                        getLobbyUseCase,
                        getLobbiesUseCase,
                        joinLobbyUseCase,
                        leaveLobbyUseCase,
                        new LobbyResponseMapper()));
        resourceConfig.register(new LobbyExceptionMapper());
        resourceConfig.register(new LobbyNotFoundExceptionMapper());
    }

}
