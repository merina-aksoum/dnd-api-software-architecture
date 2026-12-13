package Lobby.api;

import Lobby.api.dto.CreateLobbyRequest;
import Lobby.application.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

import java.net.URI;

@Path("/lobbies")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class LobbyResource {
    /** Identifie le joueur connecté (pas encore d'authentification). */
    static final String PLAYER_ID_HEADER = "X-Player-Id";
    static final String PLAYER_NAME_HEADER = "X-Player-Name";

    private final CreateLobbyUseCase createLobbyUseCase;
    private final CreateLobbyRequestMapper requestMapper;
    private final GetLobbyUseCase getLobbyUseCase;
    private final JoinLobbyUseCase joinLobbyUseCase;
    private final LobbyResponseMapper responseMapper;

    public LobbyResource(
            CreateLobbyUseCase createLobbyUseCase,
            CreateLobbyRequestMapper requestMapper,
            GetLobbyUseCase getLobbyUseCase,
            JoinLobbyUseCase joinLobbyUseCase,
            LobbyResponseMapper responseMapper) {
        this.createLobbyUseCase = createLobbyUseCase;
        this.requestMapper = requestMapper;
        this.getLobbyUseCase = getLobbyUseCase;
        this.joinLobbyUseCase = joinLobbyUseCase;
        this.responseMapper = responseMapper;
    }

    @POST
    public Response createLobby(
            @NotNull @Valid CreateLobbyRequest request,
            @Context UriInfo uriInfo) {
        CreateLobbyCommand command = requestMapper.toCommand(request.lobbyId(), request);
        LobbyOutput lobby = createLobbyUseCase.execute(command);
        URI location = uriInfo.getAbsolutePathBuilder().path(lobby.lobbyId()).build();
        return Response.created(location).entity(responseMapper.toResponse(lobby)).build();
    }

    @GET
    @Path("{lobbyId}")
    public Response getLobby(@PathParam("lobbyId") String lobbyId) {
        LobbyOutput lobby = getLobbyUseCase.execute(new GetLobbyQuery(lobbyId));
        return Response.ok(responseMapper.toResponse(lobby)).build();
    }

    /** L3 — Rejoindre un lobby. Aucun corps : c'est le joueur connecté qui rejoint. */
    @POST
    @Path("{lobbyId}/players")
    public Response joinLobby(
            @PathParam("lobbyId") String lobbyId,
            @HeaderParam(PLAYER_ID_HEADER) @NotNull String playerId,
            @HeaderParam(PLAYER_NAME_HEADER) String playerName,
            @Context UriInfo uriInfo) {
        String username = playerName == null || playerName.isBlank() ? playerId : playerName;
        LobbyOutput lobby = joinLobbyUseCase.execute(
                new JoinLobbyCommand(lobbyId, playerId, username));

        // Location: /lobbies/{lobbyId}/players/{playerId}
        URI location = uriInfo.getAbsolutePathBuilder().path(playerId).build();
        return Response.created(location).entity(responseMapper.toResponse(lobby)).build();
    }
}
