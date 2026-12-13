package Lobby.domain;

import Lobby.domain.exception.InvalidCapacityException;

public record Capacity(int value) {
    public static final int MAX_PLAYERS = 4;
    private static final int MIN_PLAYERS = 1;

    public Capacity {
        if (value > MAX_PLAYERS || value < MIN_PLAYERS) {
            throw new InvalidCapacityException(value);
        }
    }

    public static Capacity defaultCapacity() {
        return new Capacity(MAX_PLAYERS);
    }

    public boolean isReachedBy(int playerCount) {
        return playerCount >= value;
    }

    public int availableSeats(int playerCount) {
        return Math.max(0, value - playerCount);
    }
}
