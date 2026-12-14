package lobby.domain;

import player.domain.PlayerId;

public record LobbyOverview(
                LobbyId id,
                PlayerId hostId,
                int playerCount,
                Capacity maxPlayers) {
}
