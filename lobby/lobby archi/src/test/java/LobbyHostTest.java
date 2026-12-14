import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import Lobby.domain.Lobby;
import Lobby.domain.LobbyHost;
import Lobby.domain.LobbyPlayer;

public class LobbyHostTest {
    private final LobbyPlayer lynn = new LobbyPlayer("1", "Lynn");
    private final LobbyPlayer merina = new LobbyPlayer("2", "Merina");

    @Test
    void first_joined_player_host() {
        LobbyHost lobbyHost = new LobbyHost();
        
        lobbyHost.add(lynn);
        lobbyHost.add(merina);

        assertTrue(lobbyHost.isHost("1"));
        assertFalse(lobbyHost.isHost("2"));
    }

    @Test
    void host_replacement() {
        LobbyHost lobbyHost = new LobbyHost();
        lobbyHost.add(lynn);
        lobbyHost.add(merina);

        lobbyHost.remove("1");
        assertTrue(lobbyHost.isHost("2"));
    }

    @Test
    void add_players_grandeur_deux() {
        LobbyHost lobbyHost =new LobbyHost();

        lobbyHost.add(lynn);
        lobbyHost.add(merina);

        assertEquals(2,lobbyHost.size());
    }
}
