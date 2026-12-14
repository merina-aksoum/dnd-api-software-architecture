package Lobby.domain;

import java.util.Objects;
import java.util.Optional;

public class LobbyPlayer {
    private final String id;
    private final String username;
    private String heroId;

    public LobbyPlayer(String id, String username) {
        this.id = Objects.requireNonNull(id, "Lobby player id must not be null");
        this.username = Objects.requireNonNull(username, "Lobby player name must not be null");
    }

    public String id() {
        return id;
    }
    public String username() {
        return username;
    }

    public boolean hasId(String playerId) {
    return id.equals(playerId);
    }

    public Optional<String> heroId() {
        return Optional.ofNullable(heroId);
    }

    public boolean hasSelectedHero() {
        return heroId != null;
    }

    public void selectHero(String heroId) {
        this.heroId = Objects.requireNonNull(heroId);
    }

    @Override
    public boolean equals(Object o) {
      return o instanceof LobbyPlayer && this.id.equals(((LobbyPlayer) o).id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}