package player.application;

import java.util.List;

public record GetPlayersQuery(List<String> playerIds) {
}
