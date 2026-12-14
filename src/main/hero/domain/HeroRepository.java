package main.hero.domain;

import main.hero.domain.name.Name;

import java.util.UUID;

public interface HeroRepository {
    void save(Hero hero);
    Hero fetchById(UUID id);
    boolean isNameTaken(String name);
}
