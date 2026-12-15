package game.appli;

import java.util.List;

public record GameOutput( 
    String id,
    String lobbyId,
    String mode,
    String etat,
    String winnerHeroId,
    List<HeroOutput> heroes) {

        public record HeroOutput(String id, String name, String playerId, int level, int currentHitPoints, int maxHitPoints){

        }
}

