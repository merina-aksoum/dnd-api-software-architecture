package Lobby.api.dto;

import java.util.List;

public record GetLobbyResponse(
        String lobbyId,
        int capacity,
        String status,
        int availableSeats,
        List<LobbyPlayerResponse> players) {
}
