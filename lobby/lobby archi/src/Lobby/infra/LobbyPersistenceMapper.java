package Lobby.infra;

import Lobby.domain.Capacity;
import Lobby.domain.Lobby;
import Lobby.domain.LobbyId;
import Lobby.domain.LobbyPlayer;
import Lobby.domain.LobbyStatus;
import Lobby.infra.LobbyPersistenceModel.PlayerPersistenceModel;

public class LobbyPersistenceMapper {
    public LobbyPersistenceModel toPersistence(Lobby lobby) {
        return new LobbyPersistenceModel(
                lobby.lobbyId().value(),
                lobby.capacity().value(),
                lobby.status().name(), // name() = "WAITING", relu par valueOf()
                lobby.players().stream()
                        .map(p -> new PlayerPersistenceModel(p.id(), p.username()))
                        .toList());
    }

    public Lobby toDomain(LobbyPersistenceModel model) {
        return new Lobby(
                new LobbyId(model.lobbyId()),
                new Capacity(model.capacity()),
                LobbyStatus.valueOf(model.status()),
                model.players().stream()
                        .map(p -> new LobbyPlayer(p.id(), p.username()))
                        .toList());
    }
}
