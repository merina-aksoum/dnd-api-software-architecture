package game.appli;

import java.util.ArrayList;
import java.util.List;

import game.domain.Game;
import game.domain.GameHero;

public class GameOutputMapper {
    public GameOutput toOutput(Game game) {
        List<GameOutput.HeroOutput> heroes = new ArrayList<>();
        for (GameHero hero : game.heroes()) {
            heroes.add(new GameOutput.HeroOutput(
                hero.id(),
                hero.name(),
                hero.playerId(),
                hero.level(),
                hero.currentHitPoints(),
                hero.maxHitPoints()));
        }
        return new GameOutput(
             game.id().value(),
                game.lobbyId(),
                Game.MODE,
                game.etat(),
                game.winnerHeroId(),
                heroes);       
    }
}
