package br.com.chess;

import br.com.boardgame.Board;
import br.com.boardgame.Position;
import br.com.chess.piece.King;
import br.com.chess.piece.Rook;

public class ChessMatch {

    private Board board;

    public ChessMatch() {
        board = new Board(8, 8);
        initialSetup();
    }
    public ChessPiece[][] getPieces(){

       ChessPiece[][] mat = new ChessPiece[board.getRows()][board.getColumns()];
               for (int i=0; i<board.getRows(); i++) {
                   for (int j=0; j<board.getColumns(); j++){
                       mat[i][j] = (ChessPiece) board.piece(i, j);
                   }
               }
               return mat;
        }
        public void initialSetup(){
            board.placePiece(new Rook(board, Color.WHITE), new Position(1, 1));
            board.placePiece(new King(board, Color.BLACK), new Position(0, 4));
        }

    }

