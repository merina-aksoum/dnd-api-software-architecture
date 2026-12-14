package player.application;

import java.util.List;

public record PlayerOutput(
                String id,
                String username,
                String email,
                List<String> heroIds) {
}
