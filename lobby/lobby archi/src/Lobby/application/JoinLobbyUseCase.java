package Lobby.application;

import Lobby.domain.Lobby;
import Lobby.domain.LobbyId;
import Lobby.domain.LobbyPlayer;
import Lobby.domain.LobbyRepository;
import Lobby.domain.exception.AlreadyInLobbyException;

public class JoinLobbyUseCase {
    private final LobbyRepository lobbyRepository;
    private final LobbyOutputMapper outputMapper;

    public JoinLobbyUseCase(LobbyRepository lobbyRepository,
                            LobbyOutputMapper outputMapper) {
        this.lobbyRepository = lobbyRepository;
        this.outputMapper = outputMapper;
    }

    public LobbyOutput execute(JoinLobbyCommand command) {
        // 404 LOBBY_NOT_FOUND
        Lobby lobby = lobbyRepository.fetchById(new LobbyId(command.lobbyId()));
        LobbyPlayer player = new LobbyPlayer(command.playerId(), command.playerUsername());

        // 409 ALREADY_IN_LOBBY : membre d'un AUTRE lobby ouvert
        lobbyRepository.findOpenLobbyOf(player.id())
                .filter(other -> !other.equals(lobby))
                .ifPresent(other -> {
                    throw new AlreadyInLobbyException(player.id(), other.lobbyId());
                });

        // 409 GAME_ALREADY_STARTED / ALREADY_MEMBER / LOBBY_FULL
        lobby.join(player);

        lobbyRepository.save(lobby);
        return outputMapper.toOutput(lobby);
    }
}
