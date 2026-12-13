package Lobby.application;

import java.util.List;

public record LobbyOutput(
        String lobbyId,
        int capacity,
        String status,
        int availableSeats,
        List<LobbyPlayerOutput> players) {}
