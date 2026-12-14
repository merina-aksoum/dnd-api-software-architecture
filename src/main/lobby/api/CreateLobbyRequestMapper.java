package lobby.api;

import lobby.api.dto.CreateLobbyRequest;
import lobby.application.CreateLobbyCommand;

public class CreateLobbyRequestMapper {

    public CreateLobbyCommand toCommand(String lobbyId, CreateLobbyRequest request) {
        return new CreateLobbyCommand(
                lobbyId,
                request.capacity(),
                request.status());
    }
}
