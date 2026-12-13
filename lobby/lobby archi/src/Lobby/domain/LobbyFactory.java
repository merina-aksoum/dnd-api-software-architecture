package Lobby.domain;

import java.util.List;

public class LobbyFactory {

    public Lobby create(int capacity) {
        return new Lobby(
                LobbyId.generate(),
                new Capacity(capacity),
                LobbyStatus.WAITING,
                List.of());
    }
}
