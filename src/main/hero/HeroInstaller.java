package main.hero;

import main.hero.domain.Hero;
import main.hero.api.HeroNameTakenExceptionMapper;
import main.hero.api.InvalidHeroNameExceptionMapper;
import main.hero.application.CreateHeroUseCase;
import main.hero.application.GetHeroUseCase;
import main.hero.application.HeroOutputMapper;
import main.hero.domain.HeroFactory;
import main.hero.domain.HeroRepository;
import main.hero.infrastructure.HeroPersistenceMapper;
import main.hero.infrastructure.InMemoryHeroRepository;
import org.glassfish.jersey.server.ResourceConfig;

public class HeroInstaller {
    private final HeroRepository heroRepository;
    private final GetHeroUseCase getHeroUseCase;

    public HeroInstaller() {
        this.heroRepository = new InMemoryHeroRepository(new HeroPersistenceMapper());
        this.getHeroUseCase = new GetHeroUseCase(heroRepository, new HeroOutputMapper()); //output mapper
    }

    public void install(ResourceConfig resourceConfig) {
        HeroOutputMapper outputMapper = new HeroOutputMapper();
        CreateHeroUseCase createHeroUseCase = new CreateHeroUseCase(
                new HeroFactory(), heroRepository, outputMapper);
        GetHeroUseCase getHeroUseCase = new GetHeroUseCase(heroRepository, outputMapper);
        resourceConfig.register(new HeroNameTakenExceptionMapper());
        resourceConfig.register(new InvalidHeroNameExceptionMapper());
    }

    public GetHeroUseCase getHeroUseCase() {return getHeroUseCase; }

}
