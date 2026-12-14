package player.application;

import player.domain.HeroId;
import player.domain.Player;

import java.util.ArrayList;
import java.util.List;

public class PlayerOutputMapper {
    public PlayerOutput toOutput(Player player) {
        List<String> heroIds = new ArrayList<>();
        for (HeroId heroId : player.heroes()) {
            heroIds.add(heroId.value());
        }
        return new PlayerOutput(
                player.id().value(),
                player.username().value(),
                player.email().value(),
                heroIds);
    }
}
