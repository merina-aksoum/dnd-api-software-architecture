package game.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import game.domain.Exceptions.GameForbiddenException;

public class Game {
    public static final String MODE = "FREE_FOR_ALL";
    public static final String INGAME = "IN_PROGRESS";
    public static final String FINISHED = "FINISHED";
    private final GameId id;
    private final String lobbyId;
    private final List <GameHero> heroes;

    public Game(GameId id, String lobbyId, List<GameHero> heroes) {
        this.id = Objects.requireNonNull(id);
        this.lobbyId = Objects.requireNonNull(lobbyId);
        this.heroes = new ArrayList<>(heroes);
    }

    public GameId id() {
        return id;
    }

    public String lobbyId() {
        return lobbyId;
    }

    public List<GameHero> heroes() {
        return List.copyOf(heroes);
    }

    public void ensurePlayerInGame(String playerId) {
        for (GameHero hero : heroes) {
            if (hero.belongsTo(playerId)) {
                return;
            }
        } 
        throw new GameForbiddenException(playerId);
    }

    public int standingHeroes() {
        int count = 0;
        for (GameHero hero : heroes) {
            if (hero.isStanding()) {
                count++;
            }
        }
        return count;
    }

    public String etat() {
        if (standingHeroes() <= 1) {
            return FINISHED;
        }
        return INGAME;
    } 

    public String winnerHeroId() {
        if(etat().equals(INGAME)) {
            return null;
        }

        for (GameHero hero : heroes) {
            if (hero.isStanding()) {
                return hero.id();
            }
        }
        return null;
    }
}
