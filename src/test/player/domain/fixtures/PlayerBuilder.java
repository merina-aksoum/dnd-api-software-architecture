package player.domain.fixtures;

import static player.domain.fixtures.EmailFixture.aEmail;
import static player.domain.fixtures.PasswordFixture.aPassword;
import static player.domain.fixtures.PlayerIdFixture.aPlayerId;
import static player.domain.fixtures.UsernameFixture.aUsername;

import player.domain.*;

import java.util.ArrayList;

public class PlayerBuilder {
    private PlayerId playerId = aPlayerId();
    private Username username = aUsername();
    private Email email = aEmail();
    private Password password = aPassword();

    public static PlayerBuilder aPlayer() {
        return new PlayerBuilder();
    }

    public PlayerBuilder withId(PlayerId playerId) {
        this.playerId = playerId;
        return this;
    }

    public PlayerBuilder withUsername(Username username) {
        this.username = username;
        return this;
    }

    public PlayerBuilder withEmail(Email email) {
        this.email = email;
        return this;
    }

    public PlayerBuilder withPassword(Password password) {
        this.password = password;
        return this;
    }

    public Player build() {
        return new Player(
                playerId, username, email,password, new ArrayList<>());
    }
}