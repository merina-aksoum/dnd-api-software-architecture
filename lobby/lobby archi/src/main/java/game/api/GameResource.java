package game.api;

import game.appli.GameOutput;
import game.appli.GetGameQuery;
import game.appli.GetGameUseCase;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.HeaderParam;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.core.Response;

@Path("/game")
public class GameResource {
    private final GetGameUseCase getGameUseCase;
    private final GameResponseMapper responseMapper;
    
    public GameResource(GetGameUseCase getGameUseCase, GameResponseMapper responseMapper) {
        this.getGameUseCase = getGameUseCase;
        this.responseMapper =responseMapper;
    }

    @GET
    @Path("{gameId}")
    public Response getGame(@PathParam("gameId") String gameId, @HeaderParam("Player") String playerId) {
        GameOutput output = getGameUseCase.execute(new GetGameQuery(gameId, playerId));
        return Response.ok(responseMapper.toResponse(output)).build();
    }
}
