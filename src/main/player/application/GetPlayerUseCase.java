package player.application;

import player.domain.PlayerId;
import player.domain.PlayerRepository;
import player.domain.Player;
import player.domain.exception.PlayerNotFoundException;

public class GetPlayerUseCase {

    private final PlayerRepository playerRepository;
    private final PlayerOutputMapper outputMapper;

    public GetPlayerUseCase(PlayerRepository playerRepository, PlayerOutputMapper outputMapper) {
        this.playerRepository = playerRepository;
        this.outputMapper = outputMapper;
    }

    public PlayerOutput execute(GetPlayerQuery query) {
        PlayerId playerId = new PlayerId(query.playerId());
        Player player = playerRepository.fetchById(playerId);

        if (player == null) {
            throw new PlayerNotFoundException(playerId);
        }

        return outputMapper.toOutput(player);
    }
}
