package game.api;

import java.util.ArrayList;
import java.util.List;

import game.appli.GameOutput;

public class GameResponseMapper {
    public GameResponse toResponse(GameOutput output) {
        List<GameResponse.HeroResponse> heroes = new ArrayList<>();
        for (GameOutput.HeroOutput hero : output.heroes()) {
            heroes.add(new GameResponse.HeroResponse(
                hero.id(),
                hero.name(),
                hero.playerId(),
                hero.level(),
                new GameResponse.HitPointsResponse(
                    hero.currentHitPoints(), hero.maxHitPoints())));
        }
        return new GameResponse(
            output.id(),
            output.lobbyId(),
            output.mode(),
            output.etat(),
            output.winnerHeroId(),
            heroes);
    }
}
