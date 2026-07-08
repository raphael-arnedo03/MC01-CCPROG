

public class MC01Driver {
    
    public static void main(String[] args)
    {

        Player playerOne = new Player("White");
        Player playerTwo = new Player("Black");
        Animal[] animalsTemp = new Animal[8];
        Terrain[][] terrainTemp = new Terrain[9][7];
        Board boardTemp = new Board(terrainTemp);
        Game NG = new Game(playerOne, playerTwo, animalsTemp, boardTemp);

    }

    // javac MC01Driver.java
}
