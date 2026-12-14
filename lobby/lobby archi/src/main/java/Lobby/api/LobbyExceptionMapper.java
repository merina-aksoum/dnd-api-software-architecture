package Lobby.api;

import Lobby.domain.exception.LobbyException;
import Lobby.domain.exception.LobbyNotFoundException;
import Lobby.domain.exception.NotHostException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class LobbyExceptionMapper implements ExceptionMapper<LobbyException> {
    private static final int UNPROCESSABLE_CONTENT = 422;

    @Override
    public Response toResponse(LobbyException exception) {
        int status = 409;
        
        if (exception instanceof NotHostException) {
            status = 403;
        } else if (exception instanceof LobbyNotFoundException) {
            status = 404;
        }

        return Response.status(UNPROCESSABLE_CONTENT)
                .type(MediaType.TEXT_PLAIN)
                .entity(exception.getMessage())
                .build();
    }
}
