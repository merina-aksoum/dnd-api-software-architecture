package hero;

import hero.domain.Hero;
import hero.api.HeroNameTakenExceptionMapper;
import hero.api.InvalidHeroNameExceptionMapper;
import hero.application.CreateHeroUseCase;
import hero.application.GetHeroUseCase;
import hero.application.HeroOutputMapper;
import hero.domain.HeroFactory;
import hero.domain.HeroRepository;
import hero.infrastructure.HeroPersistenceMapper;
import hero.infrastructure.InMemoryHeroRepository;
import org.glassfish.jersey.server.ResourceConfig;

public class HeroInstaller {
    private final HeroRepository heroRepository;
    private final GetHeroUseCase getHeroUseCase;

    public HeroInstaller() {
        this.heroRepository = new InMemoryHeroRepository(new HeroPersistenceMapper());
        this.getHeroUseCase = new GetHeroUseCase(heroRepository, new HeroOutputMapper()); // output mapper
    }

    public void install(ResourceConfig resourceConfig) {
        HeroOutputMapper outputMapper = new HeroOutputMapper();
        CreateHeroUseCase createHeroUseCase = new CreateHeroUseCase(
                new HeroFactory(), heroRepository, outputMapper);
        GetHeroUseCase getHeroUseCase = new GetHeroUseCase(heroRepository, outputMapper);
        resourceConfig.register(new HeroNameTakenExceptionMapper());
        resourceConfig.register(new InvalidHeroNameExceptionMapper());
    }

    public GetHeroUseCase getHeroUseCase() {
        return getHeroUseCase;
    }

}
