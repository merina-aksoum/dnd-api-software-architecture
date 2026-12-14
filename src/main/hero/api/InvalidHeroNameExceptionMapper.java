package main.hero.api;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import main.hero.domain.exceptions.InvalidNameException;

import java.util.Map;

public class InvalidHeroNameExceptionMapper implements ExceptionMapper<InvalidNameException> {
    private static final int UNPROCESSABLE_CONTENT = 422;
    @Override
        public Response toResponse(InvalidNameException exception) {
        return Response.status(UNPROCESSABLE_CONTENT)
                .type(MediaType.APPLICATION_JSON)
                .entity(Map.of("error", "INVALID_HERO_NAME", "description", exception.getMessage()))
                .build();
    }
}
