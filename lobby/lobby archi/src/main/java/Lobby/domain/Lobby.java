package Lobby.domain;

import Lobby.domain.exception.AlreadyInLobbyException;
import Lobby.domain.exception.GameAlreadyStartedException;
import Lobby.domain.exception.LobbyFullException;
import Lobby.domain.exception.LobbyNotOpenException;
import Lobby.domain.exception.NotEnoughPlayersException;
import Lobby.domain.exception.NotHostException;

import java.util.List;
import java.util.Objects;

public class Lobby {
    private static final int MIN_PLAYER_START_GAME = 2;

    private final LobbyId lobbyId;
    private final Capacity capacity;
    private LobbyStatus status;
    private final LobbyHost players = new LobbyHost();

    public Lobby(LobbyId lobbyId,
                 Capacity capacity,
                 LobbyStatus status) {
        this.lobbyId = Objects.requireNonNull(lobbyId);
        this.capacity = Objects.requireNonNull(capacity);
        this.status = Objects.requireNonNull(status);
    }

    public LobbyId lobbyId() {
        return lobbyId;
    }
    public Capacity capacity() {
        return capacity;
    }
    public LobbyStatus status() {
        return status;
    }

    public void join(LobbyPlayer player) {
        Objects.requireNonNull(player);
        if (status != LobbyStatus.WAITING) {
            throw new LobbyNotOpenException(lobbyId);
        }
        if (players.contains(player)) {
            throw new AlreadyInLobbyException(player);
        }
        if (players.size() >= capacity.value()) {
            throw new LobbyFullException();
        }
        players.add(player);
    }

    public List<LobbyPlayer> players() {
        return players.players();
    }

    public boolean isHost(String playerId) {
        return players.isHost(playerId);
    }

    public int availableSeats() {
        return capacity.availablePlayers(players.size());
    }

    public void startGame(String playerId) {
        if (!players.isHost(playerId)) {
            throw new NotHostException(playerId, lobbyId);
        }

        if (status != LobbyStatus.WAITING) {
            throw new GameAlreadyStartedException(lobbyId);
        }

        if (players.size() < MIN_PLAYER_START_GAME) {
            throw new NotEnoughPlayersException(lobbyId, MIN_PLAYER_START_GAME);
        }

        players.ensureSelectedHero();
        status = LobbyStatus.INGAME;
    }    

    @Override
    public boolean equals(Object o) {
        return o instanceof Lobby lobby && lobbyId.equals(lobby.lobbyId);
    }
    @Override
    public int hashCode() {
        return lobbyId.hashCode();
    }
}


