import java.util.Random;
import java.util.StringTokenizer;

public class DiceRoller {
    
    public static int rollDice(String die, int modifier)
    {
        StringTokenizer sT = new StringTokenizer(die, "d");
        int amount = Integer.parseInt(sT.nextToken());
        int diceValue = Integer.parseInt(sT.nextToken());
        int rolled = 0;

        for(int i = 0; i < amount; i++)
        {
            Random rand = new Random();
            rolled += rand.nextInt(diceValue) + 1;
        }

        return rolled + modifier;
    }


}
