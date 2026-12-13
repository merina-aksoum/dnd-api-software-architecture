package Lobby.domain;

import java.util.Optional;

public interface LobbyRepository {
    void save(Lobby lobby);

    /** @throws Lobby.domain.exception.LobbyNotFoundException si le lobby n'existe pas */
    Lobby fetchById(LobbyId lobbyId);

    Optional<Lobby> findById(LobbyId lobbyId);

    /** Le lobby ouvert (WAITING) dont le joueur est membre, s'il y en a un. */
    Optional<Lobby> findOpenLobbyOf(String playerId);
}
