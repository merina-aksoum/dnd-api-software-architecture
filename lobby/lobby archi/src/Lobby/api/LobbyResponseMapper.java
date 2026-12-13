package Lobby.api;

import Lobby.api.dto.GetLobbyResponse;
import Lobby.api.dto.LobbyPlayerResponse;
import Lobby.application.LobbyOutput;

public class LobbyResponseMapper {
    public GetLobbyResponse toResponse(LobbyOutput lobby) {
        return new GetLobbyResponse(
                lobby.lobbyId(),
                lobby.capacity(),
                lobby.status(),
                lobby.availableSeats(),
                lobby.players().stream()
                        .map(p -> new LobbyPlayerResponse(p.id(), p.username()))
                        .toList());
    }
}
