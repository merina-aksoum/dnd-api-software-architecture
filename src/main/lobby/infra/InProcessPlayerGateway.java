package main.lobby.infra;

import main.lobby.domain.HeroOverview;
import main.lobby.domain.LobbyPlayer;
import main.lobby.domain.PlayerGateway;
import main.player.application.GetPlayerQuery;
import main.player.application.GetPlayerUseCase;
import main.player.application.GetPlayersQuery;
import main.player.application.GetPlayersUseCase;
import main.player.application.PlayerOutput;
import main.player.domain.PlayerId;

import java.util.ArrayList;
import java.util.List;

public class InProcessPlayerGateway implements PlayerGateway {

    private final GetPlayersUseCase getPlayers;
    private final GetPlayerUseCase getPlayer;

    public InProcessPlayerGateway(GetPlayersUseCase getPlayers, GetPlayerUseCase getPlayer) {
        this.getPlayers = getPlayers;
        this.getPlayer = getPlayer;
    }

    @Override
    public List<LobbyPlayer> getLobbyPlayers(List<PlayerId> playerIds) {
        List<String> ids = new ArrayList<>();
        for (PlayerId playerId : playerIds) {
            ids.add(playerId.value());
        }
        List<PlayerOutput> players = getPlayers.execute(new GetPlayersQuery(ids));
        return toLobbyPlayers(players);
    }

    @Override
    public LobbyPlayer getLobbyPlayer(PlayerId playerId) {
        PlayerOutput player = getPlayer.execute(new GetPlayerQuery(playerId.value()));
        return toLobbyPlayer(player);
    }

    private List<LobbyPlayer> toLobbyPlayers(List<PlayerOutput> players) {
        List<LobbyPlayer> lobbyPlayers = new ArrayList<>();
        for (PlayerOutput player : players) {
            lobbyPlayers.add(toLobbyPlayer(player));
        }
        return lobbyPlayers;
    }

    private LobbyPlayer toLobbyPlayer(PlayerOutput player) {
        List<HeroOverview> heroes = new ArrayList<>();
        for (String heroId : player.heroIds()) {
            heroes.add(new HeroOverview(heroId)); //TODO: COMPLETE WITH HERO REPRESENTATION (name, class...)
        }
        return new LobbyPlayer(player.id(), player.username(), heroes);
    }
}
