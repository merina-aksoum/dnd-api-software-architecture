package game.domain;

import java.util.Objects;

public class GameHero {
    private final String id;
    private final String name;
    private final String playerId;
    private final int level;
    private final int maxHitPoints;
    private int currentHitPoints;

    public GameHero(String id, String name, String playerId, int level, int maxHitPoints) {
        this.id = Objects.requireNonNull(id);
        this.name = Objects.requireNonNull(name);
        this.playerId = Objects.requireNonNull(playerId);
        this.level = level;
        this.maxHitPoints = maxHitPoints;
        this.currentHitPoints = maxHitPoints;
    }

    public boolean isStanding() {
        return currentHitPoints > 0;
    }

    public boolean belongsTo(String playerId) {
        return this.playerId.equals(playerId);
    }

    public String id() {
        return id;
    }

    public String name() {
        return name;
    }

    public String playerId() {
        return playerId;
    }

    public int level() {
        return level;
    }

    public int currentHitPoints() {
        return currentHitPoints;
    }

    public int maxHitPoints() {
        return maxHitPoints;
    }
}
