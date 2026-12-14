package main.hero.infrastructure;

import main.hero.domain.Hero;
import main.hero.domain.HeroRepository;
import main.hero.domain.name.Name;

import java.util.Collection;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryHeroRepository implements HeroRepository {

    private final Map<String, HeroPersistenceModel> heroes = new ConcurrentHashMap<>();
    private final HeroPersistenceMapper persistenceMapper;

    public InMemoryHeroRepository(HeroPersistenceMapper persistenceMapper) {
        this.persistenceMapper = persistenceMapper;
    }

    @Override
    public void save(Hero hero) {
        HeroPersistenceModel model = persistenceMapper.toPersistence(hero);
        heroes.put(model.id(), model);
    }

    @Override
    public Hero fetchById(UUID id) {
        HeroPersistenceModel model = heroes.get(id.toString());
        return persistenceMapper.toDomain(model);
    }

    @Override
    public boolean isNameTaken(String name) {
        Collection<HeroPersistenceModel> heroModels = heroes.values();
        for (HeroPersistenceModel model : heroModels) {
            if (model.name().equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;
    }
}
