package Lobby.application;

import Lobby.domain.Lobby;

public class LobbyOutputMapper {
    public LobbyOutput toOutput(Lobby lobby) {
        return new LobbyOutput(
                lobby.lobbyId().value(),
                lobby.capacity().value(),
                lobby.status().name(),
                lobby.availableSeats(),
                lobby.players().stream()
                        .map(p -> new LobbyPlayerOutput(p.id(), p.username()))
                        .toList());
    }
}
