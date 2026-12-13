package Lobby.domain;

import Lobby.domain.exception.AlreadyMemberException;
import Lobby.domain.exception.GameAlreadyStartedException;
import Lobby.domain.exception.LobbyFullException;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Lobby {
    private final LobbyId lobbyId;
    private final Capacity capacity;
    private final LobbyStatus status;
    private final List<LobbyPlayer> players;

    public Lobby(LobbyId lobbyId,
                 Capacity capacity,
                 LobbyStatus status,
                 List<LobbyPlayer> players) {
        this.lobbyId = Objects.requireNonNull(lobbyId);
        this.capacity = Objects.requireNonNull(capacity);
        this.status = Objects.requireNonNull(status);
        this.players = new ArrayList<>(Objects.requireNonNull(players));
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

    public List<LobbyPlayer> players() {
        return List.copyOf(players);
    }

    /** Un lobby est "ouvert" tant que la partie n'est pas lancée. */
    public boolean isOpen() {
        return status == LobbyStatus.WAITING;
    }

    public boolean hasPlayer(String playerId) {
        return players.stream().anyMatch(p -> p.id().equals(playerId));
    }

    /**
     * Règles L3 propres au lobby :
     *  - personne ne rejoint un lobby dont la partie est lancée  -> GAME_ALREADY_STARTED
     *  - on ne rejoint pas un lobby dont on est déjà membre      -> ALREADY_MEMBER
     *  - jamais plus de joueurs que la capacité (max 4)          -> LOBBY_FULL
     * La règle "déjà dans un AUTRE lobby ouvert" demande de connaître les autres
     * lobbies : elle est vérifiée dans le use case (JoinLobbyUseCase).
     */
    public void join(LobbyPlayer player) {
        Objects.requireNonNull(player);
        if (!isOpen()) {
            throw new GameAlreadyStartedException(lobbyId);
        }
        if (players.contains(player)) {
            throw new AlreadyMemberException(player.id(), lobbyId);
        }
        if (capacity.isReachedBy(players.size())) {
            throw new LobbyFullException(lobbyId);
        }
        players.add(player);
    }

    public int availableSeats() {
        return capacity.availableSeats(players.size());
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Lobby other && lobbyId.equals(other.lobbyId);
    }

    @Override
    public int hashCode() {
        return lobbyId.hashCode();
    }
}
