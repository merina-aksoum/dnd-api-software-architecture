package main.hero.api;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import main.hero.domain.exceptions.NameAlreadyTakenException;

import java.util.Map;

public class HeroNameTakenExceptionMapper implements ExceptionMapper<NameAlreadyTakenException> {
    @Override
    public Response toResponse(NameAlreadyTakenException exception) {
        return Response.status(Response.Status.CONFLICT)
                .type(MediaType.APPLICATION_JSON)
                .entity(Map.of("error", "HERO_NAME_TAKEN", "description", exception.getMessage()))
                .build();
    }
}
