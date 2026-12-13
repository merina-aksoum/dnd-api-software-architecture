package Lobby.api;

import Lobby.api.dto.ErrorResponse;
import Lobby.domain.exception.InvalidCapacityException;
import Lobby.domain.exception.LobbyException;
import Lobby.domain.exception.LobbyNotFoundException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

/**
 * Traduit les erreurs métier en HTTP. Le domaine ne connaît que son code
 * (LOBBY_FULL...), c'est l'API qui choisit le statut HTTP.
 */
@Provider
public class LobbyExceptionMapper implements ExceptionMapper<LobbyException> {
    private static final int NOT_FOUND = 404;
    private static final int CONFLICT = 409;
    private static final int UNPROCESSABLE_CONTENT = 422;

    @Override
    public Response toResponse(LobbyException exception) {
        return Response.status(statusOf(exception))
                .type(MediaType.APPLICATION_JSON)
                .entity(new ErrorResponse(exception.errorCode(), exception.getMessage()))
                .build();
    }

    private static int statusOf(LobbyException exception) {
        return switch (exception) {
            case LobbyNotFoundException e -> NOT_FOUND;
            case InvalidCapacityException e -> UNPROCESSABLE_CONTENT;
            // LOBBY_FULL, ALREADY_MEMBER, ALREADY_IN_LOBBY, GAME_ALREADY_STARTED
            default -> CONFLICT;
        };
    }
}
