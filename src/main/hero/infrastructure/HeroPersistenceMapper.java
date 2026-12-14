package hero.infrastructure;

import hero.domain.Hero;
import hero.domain.HeroFactory;
import hero.domain.abilities.Ability;
import hero.domain.abilities.AbilityTypes;
import hero.domain.classes.ClassTypes;
import hero.domain.experience.ExperiencePoints;
import hero.domain.health.HealthPoints;
import hero.domain.level.Level;
import hero.domain.magic.MagicPoints;
import hero.domain.name.Name;
import hero.domain.races.RaceTypes;

import java.util.UUID;

public class HeroPersistenceMapper {

    public HeroPersistenceModel toPersistence(Hero hero) {
        return new HeroPersistenceModel(
                hero.id(),
                hero.level(),
                hero.xp(),
                hero.hp(),
                hero.mp(),
                hero.name(),
                hero.strength(),
                hero.dexterity(),
                hero.constitution(),
                hero.intelligence(),
                hero.wisdom(),
                hero.charisma(),
                hero.raceValue(),
                hero.heroClassValue());
    }

    public Hero toDomain(HeroPersistenceModel model) {
        HeroFactory factory = new HeroFactory();

        return new Hero(
                UUID.fromString(model.id()),
                new Level(model.level()),
                new ExperiencePoints(1, 1), // PLACEHOLDER
                new HealthPoints(1),
                new MagicPoints(1),
                new Name("whatever"),
                new Ability(AbilityTypes.STRENGTH, 3, 6),
                new Ability(AbilityTypes.STRENGTH, 3, 6),
                new Ability(AbilityTypes.STRENGTH, 3, 6),
                new Ability(AbilityTypes.STRENGTH, 3, 6),
                new Ability(AbilityTypes.STRENGTH, 3, 6),
                new Ability(AbilityTypes.STRENGTH, 3, 6),
                RaceTypes.valueOf(model.race()),
                ClassTypes.valueOf(model.heroClass()));

    }
}
