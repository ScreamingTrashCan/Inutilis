public class Statsheet {

    private int STR, DEX, CON, INT, WIS, CHA;
    private int adjSTR, adjDEX, adjCON, adjINT, adjWIS, adjCHA;

    public Statsheet(int STR, int DEX, int CON, int INT, int WIS, int CHA)
    {
        this.STR = STR; this.DEX = DEX; this.CON = CON;
        this.INT = INT; this.WIS = WIS; this.CHA = CHA;
    }


    @Override
    public String toString()
    {
        String str = "";
        str += "+--------------------------\n";
        str += "| STR: " + adjSTR + "  DEX: " + adjDEX + "  CON: " + adjCON + "\n";
        str += "| INT: " + adjINT + "  WIS: " + adjWIS + "  CHA: " + adjCHA + "\n";
        str += "+--------------------------\n";
        return str;
    }

    public void levelSTR(int by)
    {
        STR += by;
    }
    public void levelDEX(int by)
    {
        DEX += by;
    }
    public void levelCON(int by)
    {
        CON += by;
    }
    public void levelINT(int by)
    {
        INT += by;
    }
    public void levelWIS(int by)
    {
        WIS += by;
    }
    public void levelCHA(int by)
    {
        CHA += by;
    }


    public void normalizeAdjusted()
    {
        adjSTR = STR; adjDEX = DEX; adjCON = CON;
        adjINT = INT; adjWIS = WIS; adjCHA = CHA;
    }
    public int[] getAdjusted()
    {
        return new int[] {adjSTR, adjDEX, adjCON, adjINT, adjWIS, adjCHA};
    }


    // ---------------
    // Getter & Setter
    // ---------------
    public int STR()
    {
        return STR;
    }
    public int DEX()
    {
        return DEX;
    }
    public int CON()
    {
        return CON;
    }
    public int INT()
    {
        return INT;
    }
    public int WIS()
    {
        return WIS;
    }
    public int CHA()
    {
        return CHA;
    }

    public void setSTR(int STR)
    {
        this.STR = STR;
    }
    public void setDEX(int DEX)
    {
        this.DEX = DEX;
    }
    public void setCON(int CON)
    {
        this.CON = CON;
    }
    public void setINT(int INT)
    {
        this.INT = INT;
    }
    public void setWIS(int WIS)
    {
        this.WIS = WIS;
    }
    public void setCHA(int CHA)
    {
        this.CHA = CHA;
    }
    
}
