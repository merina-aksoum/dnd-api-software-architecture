package hero.domain;

import hero.domain.abilities.Abilities;
import hero.domain.abilities.Ability;
import hero.domain.abilities.AbilityBuilder;
import hero.domain.classes.ClassTypes;
import hero.domain.experience.ExperiencePoints;
import hero.domain.health.HealthPoints;
import hero.domain.level.Level;
import hero.domain.magic.MagicPoints;
import hero.domain.races.RaceTypes;
import hero.domain.name.Name;

import java.util.UUID;

public class HeroFactory {

        public Hero create(String nameString, int strengthValue, int dexterityValue, int constitutionValue,
                        int intelligenceValue, int wisdomValue, int charismaValue, String raceValue,
                        String heroClassValue, HeroRepository repository) {

                RaceTypes race = RaceTypes.valueOf(raceValue);
                ClassTypes heroClass = ClassTypes.valueOf(heroClassValue);

                UUID id = UUID.randomUUID();
                Level level = new Level(1);
                ExperiencePoints xp = new ExperiencePoints(0, 300);
                HealthPoints hp = new HealthPoints(heroClass.getBaseHP());

                int magicPoints = 0;

                if (heroClass.equals(ClassTypes.WIZARD)) {
                        magicPoints = 10;
                }

                MagicPoints mp = new MagicPoints(magicPoints);

                Name name = new Name(nameString, repository);

                AbilityBuilder abilityBuilder = new AbilityBuilder(strengthValue, dexterityValue, constitutionValue,
                                intelligenceValue, wisdomValue, charismaValue, race);
                Abilities abilities = abilityBuilder.setUpAbilities();

                Ability strength = abilities.getStrength();
                Ability dexterity = abilities.getDexterity();
                Ability constitution = abilities.getConstitution();
                Ability intelligence = abilities.getIntelligence();
                Ability wisdom = abilities.getWisdom();
                Ability charisma = abilities.getCharisma();

                Hero hero = new Hero(id, level, xp, hp, mp, name, strength, dexterity, constitution, intelligence,
                                wisdom, charisma, race, heroClass);

                return hero;
        }

}
