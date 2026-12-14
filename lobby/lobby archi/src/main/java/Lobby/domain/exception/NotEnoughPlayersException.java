package Lobby.domain.exception;

import Lobby.domain.LobbyId;

public class NotEnoughPlayersException extends LobbyException{

    public NotEnoughPlayersException(LobbyId lobbyId, int minimum) {
        super("NOT_ENOUGH_PLAYERS", "Il manque des joueurs : il faut au moins " + minimum
                + " joueurs pour lancer la partie du lobby " + lobbyId.value() + ".");
    }
    
    
}
