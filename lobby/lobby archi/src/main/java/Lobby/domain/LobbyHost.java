package Lobby.domain;

import Lobby.domain.exception.ActualHostException;
import Lobby.domain.exception.PlayersNotReadyException;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class LobbyHost {    
    private final ArrayList<LobbyPlayer> playerList = new ArrayList<LobbyPlayer>();


    public void add(LobbyPlayer player) {
        Objects.requireNonNull(player);
    }

    public void remove(String playerId) {
        playerList.removeIf(player -> player.id().equals(playerId));
    }

    public Optional<LobbyPlayer> host() {
        if (playerList.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(playerList.get(0));
    }

    public boolean isHost(String playerId) {
        if (playerList.isEmpty()) {
            throw new ActualHostException();
        }
        LobbyPlayer host = playerList.get(0);
        return host.hasId(playerId);
    }

    public boolean contains(LobbyPlayer player) {
        return playerList.contains(player);
    }

    public void ensureSelectedHero() {
        for (LobbyPlayer player : playerList) {
            if (!player.hasSelectedHero()) {
                throw new PlayersNotReadyException(player.id());
            }
        }
    }

    public boolean everyoneHasSelectedHero() {
        if (playerList.isEmpty()) {
            return false;
        }
        for (LobbyPlayer player : playerList) {
            if (!player.hasSelectedHero()) {
                return false;
            }
        }
        return true;
    }

    public int size() {
    return playerList.size();
    }

    public List<LobbyPlayer> players() {
        return List.copyOf(playerList);
    }
}
