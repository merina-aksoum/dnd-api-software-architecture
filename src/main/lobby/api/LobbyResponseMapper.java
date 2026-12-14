package lobby.api;

import lobby.api.dto.GetLobbyResponse;
import lobby.application.LobbyOutput;

public class LobbyResponseMapper {
    public GetLobbyResponse toResponse(LobbyOutput lobby) {
        return new GetLobbyResponse(
                lobby.lobbyId(),
                lobby.state(),
                lobby.players(),
                lobby.availableSeats());
    }

}
