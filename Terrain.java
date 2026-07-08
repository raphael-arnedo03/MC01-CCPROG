

public class Terrain {

    private String terrainType;
    private boolean needSwim;

    Terrain(String s)
    {
        if (s.equals("grass") || s.equals("river")
        || s.equals("base"))
        {
            terrainType = s;

            if (s.equals("grass"))
                needSwim = false;
            else if (s.equals("river"))
                needSwim = true;

        }
    }

    public String getTerrain()
    {
        return terrainType;
    }

    public boolean getSwim()
    {
        return needSwim;
    }
}
