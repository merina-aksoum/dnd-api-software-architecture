package game.api;

import game.domain.Exceptions.GameException;
import game.domain.Exceptions.GameForbiddenException;
import game.domain.Exceptions.GameNotFoundException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

import java.util.Map;

@Provider
public class GameExceptionMapper implements ExceptionMapper<GameException> {

    @Override
    public Response toResponse(GameException exception) {
        int status = 400;
        if (exception instanceof GameNotFoundException) {
            status = 404;
        }
        if (exception instanceof GameForbiddenException) {
            status = 403;
        }
        return Response.status(status)
                .type(MediaType.APPLICATION_JSON)
                .entity(Map.of("error", exception.errorCode()))
                .build();
    }
}