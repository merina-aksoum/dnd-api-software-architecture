package main.player.application;

import main.player.domain.Player;
import main.player.domain.PlayerId;
import main.player.domain.PlayerRepository;

import java.util.ArrayList;
import java.util.List;

public class GetPlayersUseCase {

    private final PlayerRepository playerRepository;
    private final PlayerOutputMapper outputMapper;

    public GetPlayersUseCase(PlayerRepository playerRepository, PlayerOutputMapper outputMapper) {
        this.playerRepository = playerRepository;
        this.outputMapper = outputMapper;
    }

    public List<PlayerOutput> execute(GetPlayersQuery query) {
        List<PlayerOutput> outputs = new ArrayList<>();
        for (String id : query.playerIds()) {
            Player player = playerRepository.fetchById(new PlayerId(id));
            outputs.add(outputMapper.toOutput(player));
        }
        return outputs;
    }
}
