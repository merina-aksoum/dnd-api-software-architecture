package player.infra;

import java.util.List;

public record PlayerPersistenceModel(
                String id,
                String username,
                String password,
                String email,
                List<String> heroes) {
}
