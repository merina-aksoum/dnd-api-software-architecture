package Lobby.infra;

import java.util.List;

public record LobbyPersistenceModel(
        String lobbyId,
        int capacity,
        String status,
        List<PlayerPersistenceModel> players) {

    public record PlayerPersistenceModel(String id, String username) {}
}
