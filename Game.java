import java.util.Random;
import java.util.Scanner;

public class Game {

    private int turn;
    private boolean ongoing;
    private Player[] players;
    private Animal[] animals;
    private Animal[] animalsOne;
    private Animal[] animalsTwo;
    private Board boardPlay;
    private Scanner kb; // not included in uml class diagram

    Game(Player pOne, Player pTwo, Animal[] a, Board b)
    {
        players = new Player[2];
        players[0] = pOne;
        players[1] = pTwo;
        ongoing = true;
        turn = 1;
        animals = a;
        animalsOne = new Animal[8];
        animalsTwo = new Animal[8];
        boardPlay = b;

        int i;

        for (i = 0; i < 8; i++)
        {
            switch (i)
            {
                case 0: animalsOne[i] = new Animal("mouse", 1, true, false);
                animalsTwo[i] = new Animal("mouse", 1, true, false);
                break;
                case 1: animalsOne[i] = new Animal("cat", 2, false, false);
                animalsTwo[i] = new Animal("cat", 2, false, false);
                break;
                case 2: animalsOne[i] = new Animal("wolf", 3, false, false);
                animalsTwo[i] = new Animal("wolf", 3, false, false);
                break;
                case 3: animalsOne[i] = new Animal("dog", 4, false, false);
                animalsTwo[i] = new Animal("dog", 4, false, false);
                break;
                case 4: animalsOne[i] = new Animal("leopard", 5, false, false);
                animalsTwo[i] = new Animal("leopard", 5, false, false);
                break;
                case 5: animalsOne[i] = new Animal("tiger", 6, false, true);
                animalsTwo[i] = new Animal("tiger", 6, false, true);
                break;
                case 6: animalsOne[i] = new Animal("lion", 7, false, true);
                animalsTwo[i] = new Animal("lion", 7, false, true);
                break;
                case 7: animalsOne[i] = new Animal("elephant", 8, true, false);
                animalsTwo[i] = new Animal("elephant", 8, true, false);
                break;
            }
        }

        kb = new Scanner(System.in);
        this.start();
        this.setBoard();
        players[0].setPieces(animals, boardPlay);
        players[1].setPieces(animals, boardPlay);
    }

    public void start()
    {
        Random random = new Random();
        int i, temp, j, chosen, plrOne, plrTwo;
        int[] taken = new int[8];
        String colorPick;
        //  = random.nextInt(8);

        for (i = 0; i < 8; i++)
        {
            taken[i] = i;
        }

        // fisher-yates shuffle algo to get random number
        for (i = 0; i < 8; i++)
        {
            j = random.nextInt(i + 1);

            temp = taken[i];
            taken[i] = taken[j];
            taken[j] = temp;
        }

        System.out.println("Pick a number from (1-8), Player 1");

        do
        {
            plrOne = kb.nextInt();
            if (!(plrOne >= 1 && plrOne <= 8))
                System.out.println("Invalid, pick again");

        } while (!(plrOne >= 1 && plrOne <= 8));

        System.out.println("Pick a number from (1-8), Player 2");

        do
        {
            kb.nextLine();
            plrTwo = kb.nextInt();
            if (!(plrTwo >= 1 && plrTwo <= 8))
                System.out.println("Invalid, pick again");
            else if (plrOne == plrTwo)
                System.out.println("Both of your numbers cannot be the same !");

        } while (!(plrTwo >= 1 && plrTwo <= 8) && plrOne == plrTwo);

        /*System.out.println("player one " + taken[plrOne]);
        System.out.println("player two " + taken[plrTwo]);*/

        // checks if the strength of the animal from the random number chosen by the player is stronger than
        // the other
        if (animals[taken[plrOne]].getStrength() > animals[taken[plrTwo]].getStrength())
        {
            System.out.println("Player one goes first, choose a color.");
            colorPick = kb.nextLine();

            players[0].setColor(colorPick);

            System.out.println("Player two goes second, choose a color.");
            colorPick = kb.nextLine();

            players[1].setColor(colorPick);
        }
        else
        {
            System.out.println("Player two goes first, choose a color");
            colorPick = kb.nextLine();

            players[1].setColor(colorPick);

            System.out.println("Player one goes next, choose a color");
            colorPick = kb.nextLine();

            players[0].setColor(colorPick);
        }


    }

    public void setBoard()
    {
        boardPlay.setOngoing();
        
    }

    public void changeTurn()
    {

        
    }
}
