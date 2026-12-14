package main.player.infra;

import main.player.domain.*;

import java.util.ArrayList;
import java.util.List;

public class PlayerPersistenceMapper {
    public PlayerPersistenceModel toPersistence(Player player) {
        List<String> heroIds = new ArrayList<>();
        for (HeroId heroId : player.heroes()) {
            heroIds.add(heroId.value());
        }
        return new PlayerPersistenceModel(
                player.id().value(),
                player.username().value(),
                player.password().value(),
                player.email().value(),
                heroIds
        );
    }

    public Player toDomain(PlayerPersistenceModel model) {
        List<HeroId> heroIds = new ArrayList<>();
        for (String heroId : model.heroes()) {
            heroIds.add(new HeroId(heroId));
        }
        return new Player(
                new PlayerId(model.id()),
                new Username(model.username()),
                new Email(model.email()),
                new Password(model.password()),
                heroIds);
    }
}
