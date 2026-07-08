

public class Animal {
    
    private String name;
    private int strength;
    private boolean canSwim;
    private boolean canJump;
    private String color;
    private String terrain;
    private boolean canMove;
    private boolean isAlive;

    Animal(String name, int str, boolean swim, boolean jump)
    {
        this.name = name;
        strength = str;
        canSwim = swim;
        canJump = jump;

    }

    public String getName()
    {
        return name;
    }

    public int getStrength()
    {
        return strength;
    }

    public boolean getSwim()
    {
        return canSwim;
    }

    public boolean getJump()
    {
        return canJump;
    }

    public String getColor()
    {
        return color;
    }

    public boolean getMove()
    {
        return canMove;
    }

    public boolean getAlive()
    {
        return isAlive;
    }

    public void setColor(String color)
    {
        this.color = color;
    }
}
