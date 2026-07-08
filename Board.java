

public class Board {
    
    private Terrain[][] tiles;
    private boolean ongoing;
    private int piecesAlive;
    private Animal[][] animals;

    Board(Terrain[][] t)
    {
        ongoing = false;
        piecesAlive = 0;

        tiles = t;
        tiles = new Terrain[9][7];

        int i, j;

        for (i = 0; i < 9; i++)
        {

            for (j = 0; j < 7; j++)
            {
                if ((i == 1 || i == 2 || i == 4 || i == 5) && (j >= 3 && j <= 5))
                    tiles[i][j] = new Terrain("river");
                
                else if ((i == 3 && j == 0) || (i == 3 && j == 8))
                    tiles[i][j] = new Terrain("base");

                else
                    tiles[i][j] = new Terrain("grass");
            }
        }
    }

    public void setOngoing()
    {
        ongoing = true;
    }

    public void updatePos(Animal a, int currX, int currY, int nextX, int nextY)
    {
        // updatePos called in game, inside the game, loop through the animals and call them
    }
}
