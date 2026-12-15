package game.api;

import java.util.List;

public record GameResponse(
        String id,
        String lobbyId,
        String mode,
        String state,
        String winnerHeroId,
        List<HeroResponse> heroes) {

    public record HeroResponse(String id, String name, String playerId, int level, HitPointsResponse hitPoints) {}

    public record HitPointsResponse(int current, int max) {}
}
