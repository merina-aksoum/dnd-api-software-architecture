package lobby.application;

import lobby.domain.Lobby;
import lobby.domain.LobbyId;
import lobby.domain.LobbyRepository;
import player.domain.PlayerId;

public class LeaveLobbyUseCase {

    private final LobbyRepository repository;

    public LeaveLobbyUseCase(LobbyRepository repository) {
        this.repository = repository;
    }

    public void execute(LeaveLobbyCommand command) {

        LobbyId lobbyId = new LobbyId(command.lobbyId());
        PlayerId playerId = new PlayerId(command.playerId());
        PlayerId connectedPlayerId = new PlayerId(command.connectedPlayerId());

        // exception checking

        Lobby lobby = repository.fetchById(lobbyId);
        lobby.leave(playerId);
        repository.save(lobby);
    }
}
