public class GameEngine {
private char[][] board;
private char currentPlayer;

public GameEngine(){
board = new char[3][3];
currentPlayer = 'X';
initializeBoard();
}

private void initializeBoard(){
for(int i = 0l i<3; i++){
for(int j = 0; j<3;j++){
board[i][j] = '-';
}
}
}

//TODO:Implement game logic methods
}

public void displayBoard() {
System.out.println("Current Board:");
System.out.println(" 1 2 3");
for (int i = 0; i < 3; i++) {
System.out.println((i + 1) + " ");
for (int j = 0; j<3; j++){
System.out.print(board[i][j] + " ");
}
System.out.println();
}
}

public char getCurrentPlayer(){
return currentPlayer;
}
