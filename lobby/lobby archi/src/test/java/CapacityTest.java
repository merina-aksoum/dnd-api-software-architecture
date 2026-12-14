import Lobby.domain.Capacity;
import Lobby.domain.exception.InvalidCapacityException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CapacityTest {

    private static final int MAX_PLAYERS = 4;
    private static final int MIN_PLAYERS = 1;

    @Test
    void capacity_belowMinimum_isRefused() {
        int belowMinimum = MIN_PLAYERS - 1;
        assertThrows(InvalidCapacityException.class, () -> new Capacity(belowMinimum));
    }

    @Test
    void capacity_overMaximum_isRefused() {
        int overMaximum = MAX_PLAYERS + 1;
        assertThrows(InvalidCapacityException.class, () -> new Capacity(overMaximum));
    }

    @Test
    void defaultCapacity_isMaximum() {
        Capacity capacity = Capacity.defaultCapacity();

        assertEquals(MAX_PLAYERS, capacity.value());
    }

    @Test
    void onePlayer_withRemainingSeats() {
        Capacity capacity = new Capacity(MAX_PLAYERS);
        assertEquals(3, capacity.availablePlayers(1));
    }

    @Test
    void threePlayers_withRemainingSeats() {
        Capacity capacity = new Capacity(MAX_PLAYERS);
        assertEquals(1, capacity.availablePlayers(3));
    }

}