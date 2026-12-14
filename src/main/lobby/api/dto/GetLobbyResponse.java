package lobby.api.dto;

import lobby.domain.LobbyPlayer;

import java.util.List;

public record GetLobbyResponse(
                String lobbyId,
                String state,
                List<LobbyPlayer> players,
                int availableSeats) {
}
