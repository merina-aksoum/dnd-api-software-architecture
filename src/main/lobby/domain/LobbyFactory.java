package main.lobby.domain;

import java.util.ArrayList;

public class LobbyFactory {
    public Lobby create(
            String lobbyId,
            int capacity,
            String status) {

        return new Lobby(
                LobbyId.generate(),
                LobbyStatus.STARTED,
                null, //TODO: host id
                new Capacity(capacity),
                new ArrayList<>());
    }
}
