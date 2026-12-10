package br.com.application;

import br.com.boardgame.Board;
import br.com.boardgame.Position;
import br.com.chess.ChessMatch;

public class Main {
    public static void main(String[] args){
        ChessMatch chessMatch = new ChessMatch();
        UI.printBoard(chessMatch.getPieces());


    }


}
