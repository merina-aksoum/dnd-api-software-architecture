package Lobby.infra;

import Lobby.domain.Lobby;
import Lobby.domain.LobbyId;
import Lobby.domain.LobbyRepository;
import Lobby.domain.LobbyStatus;
import Lobby.domain.exception.LobbyNotFoundException;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryLobbyRepository implements LobbyRepository {
    private final Map<String, LobbyPersistenceModel> lobbies = new ConcurrentHashMap<>();
    private final LobbyPersistenceMapper persistenceMapper;

    public InMemoryLobbyRepository(LobbyPersistenceMapper persistenceMapper) {
        this.persistenceMapper = persistenceMapper;
    }

    @Override
    public void save(Lobby lobby) {
        LobbyPersistenceModel model = persistenceMapper.toPersistence(lobby);
        lobbies.put(model.lobbyId(), model);
    }

    @Override
    public Lobby fetchById(LobbyId lobbyId) {
        return findById(lobbyId).orElseThrow(() -> new LobbyNotFoundException(lobbyId));
    }

    @Override
    public Optional<Lobby> findById(LobbyId lobbyId) {
        return Optional.ofNullable(lobbies.get(lobbyId.value()))
                .map(persistenceMapper::toDomain);
    }

    @Override
    public Optional<Lobby> findOpenLobbyOf(String playerId) {
        return lobbies.values().stream()
                .filter(m -> LobbyStatus.WAITING.name().equals(m.status()))
                .filter(m -> m.players().stream().anyMatch(p -> p.id().equals(playerId)))
                .findFirst()
                .map(persistenceMapper::toDomain);
    }
}
