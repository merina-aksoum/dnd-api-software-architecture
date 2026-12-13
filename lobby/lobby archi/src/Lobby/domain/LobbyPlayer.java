package Lobby.domain;

import java.util.Objects;

public class LobbyPlayer {
    private final String id;
    private final String username;

    public LobbyPlayer(String id, String username) {
        this.id = Objects.requireNonNull(id, "Lobby player id must not be null");
        this.username = Objects.requireNonNull(username, "Lobby player username must not be null");
    }

    public String id() {
        return id;
    }

    public String username() {
        return username;
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof LobbyPlayer other && id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
