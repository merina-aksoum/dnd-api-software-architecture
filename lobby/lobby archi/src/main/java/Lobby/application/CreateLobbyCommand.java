package Lobby.application;

public record CreateLobbyCommand(
        String lobbyId,
        int lobbyCapacity,
        String status,
        String playedId,
        String playerName) {}
