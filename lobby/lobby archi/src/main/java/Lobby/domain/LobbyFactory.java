package Lobby.domain;


public class LobbyFactory {
    private final Capacity capacity;

    public LobbyFactory() {
        this.capacity = Capacity.defaultCapacity();
    }

    public Lobby create(
            String lobbyId,
            int capacity,
            String status,
            LobbyPlayer lobbyHost) {

        return new Lobby(
                LobbyId.generate(),
                new Capacity(capacity),
                LobbyStatus.WAITING);
    }
}
