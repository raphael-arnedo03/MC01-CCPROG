

public class Player {
    
    private Animal[] pieces;
    private int piecesCount;
    private boolean win;
    private boolean isTurn;
    private String color;

    Player(String color)
    {
        this.color = color;
        piecesCount = 8;
        win = false;
        isTurn = false;
    }

    public void setPieces(Animal[] pieces, Board b)
    {

    }

    public boolean getWin()
    {
        return win;
    }

    public boolean getTurn()
    {
        return isTurn;
    }

    public void setTurn()
    {
        if (isTurn)
            isTurn = false;
        else
            isTurn = true;
    }

    public void setWin()
    {
        win = true;
    }

    public void setColor(String color)
    {
        this.color = color;
    }
}
