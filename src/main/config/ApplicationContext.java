package main.config;

import main.hero.HeroInstaller;
import main.lobby.LobbyInstaller;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.server.ServerProperties;
import main.player.PlayerInstaller;

public final class ApplicationContext {

    private ApplicationContext() {
    }

    public static ResourceConfig createResourceConfig() {
        ResourceConfig resourceConfig = new ResourceConfig().property(ServerProperties.BV_SEND_ERROR_IN_RESPONSE, true);
        PlayerInstaller playerInstaller = new PlayerInstaller();
        playerInstaller.install(resourceConfig);
        HeroInstaller heroInstaller = new HeroInstaller();
        heroInstaller.install(resourceConfig);
        LobbyInstaller lobbyInstaller = new LobbyInstaller(
                playerInstaller.getPlayersUseCase(),
                playerInstaller.getPlayerUseCase());
        lobbyInstaller.install(resourceConfig);


        return resourceConfig;
    }
}