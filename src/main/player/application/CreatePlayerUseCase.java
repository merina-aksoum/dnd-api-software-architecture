package player.application;

import player.domain.PlayerFactory;
import player.domain.PlayerId;
import player.domain.PlayerRepository;
import player.domain.Player;
import player.domain.exception.EmailAlreadyTakenException;
import player.domain.exception.UsernameAlreadyTakenException;

public class CreatePlayerUseCase {
    private final PlayerFactory playerFactory;
    private final PlayerRepository playerRepository;
    private final PlayerOutputMapper outputMapper;

    public CreatePlayerUseCase(
            PlayerFactory playerFactory,
            PlayerRepository playerRepository,
            PlayerOutputMapper outputMapper) {
        this.playerFactory = playerFactory;
        this.playerRepository = playerRepository;
        this.outputMapper = outputMapper;
    }

    public PlayerOutput execute(CreatePlayerCommand command) {
        String username = command.username();
        String email = command.email();

        if (playerRepository.isUsernameTaken(username)) {
            throw new UsernameAlreadyTakenException();
        }

        if (playerRepository.isEmailTaken(email)) {
            throw new EmailAlreadyTakenException();
        }

        Player player = playerFactory.create(
                command.username(),
                command.password(),
                command.email());

        playerRepository.save(player);

        return outputMapper.toOutput(player);
    }
}
