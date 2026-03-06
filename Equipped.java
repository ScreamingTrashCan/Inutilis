public class Equipped {

    private boolean twoHanded;
    private Weapons main;
    private OffHand offhand;

    private static Weapons[] twoHandedWeapons = new Weapons[] {Weapons.Greatsword, Weapons.Hammer, Weapons.Bow, Weapons.Trident, Weapons.Spear};

    public enum Weapons {
        Sword,
        Greatsword,
        Rapier,
        Mace,
        Hammer,
        Bow,
        Quarterstaff,
        Trident,
        Spear,
        Whip
    }
    public enum OffHand {
        Shield,
        Dagger,
        None
    }

    public Equipped(Weapons w, OffHand o)
    {
        main = w;
        offhand = o;
    }

    // ---------------
    // Getter & Setter
    // ---------------
    public boolean isTwoHanded()
    {
        return twoHanded;
    }

    public void equipMain(Weapons weapon)
    {
        main = weapon;
        twoHanded = false;
        for (Weapons twoHand : twoHandedWeapons) {
            if(weapon.equals(twoHand))
            {
                twoHanded = true;
            }
        }
    }
    public void equipOff(OffHand off)
    {
        if(!twoHanded)
        {
            offhand = off;
        }
    }

    public Weapons main()
    {
        return main;
    }
    public OffHand offhand()
    {
        return offhand;
    }

    public static boolean isTwoHandedWeapon(Weapons w)
    {
        boolean t = false;
        for (Weapons twoHand : twoHandedWeapons) {
            if(w.equals(twoHand))
            {
                t = true;
            }
        }
        return t;
    }

    // Attack with Weapon
    public static int damageFrom(Weapons w, OffHand o, Statsheet stats)
    {
        int dmg = 0;
        String die = "";
        String damageType = "";

        switch(w)
        {
            case Weapons.Sword:
                die = "1d10";
                damageType = "STR";
                break;
            case Weapons.Greatsword:
                die = "2d6";
                damageType = "STR";
                break;
            case Weapons.Rapier:
                if(o == OffHand.None || o == null)
                {
                    die = "1d12";
                }
                else
                {
                    die = "1d10";
                }
                damageType = "DEX";
                break;
            case Weapons.Mace:
                die = "1d10";
                damageType = "STR";
                break;
            case Weapons.Hammer:
                die = "2d6";
                damageType = "STR";
                break;
            case Weapons.Bow:
                die = "1d10";
                damageType = "DEX";
                break;
            case Weapons.Quarterstaff:
                die = "1d8";
                damageType = "DEX";
                break;
            case Weapons.Trident:
                die = "1d12";
                damageType = "DEX";
                break;
            case Weapons.Spear:
                die = "1d12";
                damageType = "DEX";
                break;
            case Weapons.Whip:
                die = "2d4";
                damageType = "DEX";
                break;
        }

        if(damageType.equals("STR"))
        {
            dmg = DiceRoller.rollDice(die, stats.getAdjusted()[0]/4);
        }
        else
        {
            dmg = DiceRoller.rollDice(die, stats.getAdjusted()[1]/4);
        }

        if(o != null) {
        if(o.equals(OffHand.Dagger))
        {
            dmg += DiceRoller.rollDice("1d4", stats.getAdjusted()[1]/4);
        }}

        return dmg;

    }
    
}
