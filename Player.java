import java.util.*;

public class Player {

    public Statsheet stats;
    private int health, maxhealth, ac, level;
    private String name;
    private String playerKey;

    private Armors armor;
    private Equipped equipment;

    public Player(Statsheet stats, String name)
    {
        this.stats = stats;
        this.name = name;
        level = 1;
    }
    public Player(String redeemedKey)
    {
        try {
        StringTokenizer st = new StringTokenizer(redeemedKey, ",");
        ArrayList<String> elements = new ArrayList<String>();
        while(st.hasMoreTokens())
        {
            elements.add(st.nextToken());
        }
        name = elements.get(0).substring(1);

        try
        {
            stats = new Statsheet(Integer.parseInt(elements.get(2)), Integer.parseInt(elements.get(3)), Integer.parseInt(elements.get(4)), Integer.parseInt(elements.get(5)), Integer.parseInt(elements.get(6)), Integer.parseInt(elements.get(7)));
            stats.normalizeAdjusted();
        }
        catch (Exception e)
        {
            System.out.println("Error: Could not redeem player key.");
            System.exit(1);
        }
        Equipped.Weapons main = null;
        switch(elements.get(9))
        {
            case "s":
                    main = Equipped.Weapons.Sword;
                    break;
                case "gs":
                    main = Equipped.Weapons.Greatsword;
                    break;
                case "r":
                    main = Equipped.Weapons.Rapier;
                    break;
                case "m":
                    main = Equipped.Weapons.Mace;
                    break;
                case "h":
                    main = Equipped.Weapons.Hammer;
                    break;
                case "b":
                    main = Equipped.Weapons.Bow;
                    break;
                case "q":
                    main = Equipped.Weapons.Quarterstaff;
                    break;
                case "t":
                    main = Equipped.Weapons.Trident;
                    break;
                case "sp":
                    main = Equipped.Weapons.Spear;
                    break;
                case "w":
                    main = Equipped.Weapons.Whip;
                    break;
        }
        Equipped.OffHand offhand = null;
        switch(elements.get(10))
        {
            case "s":
                        offhand = Equipped.OffHand.Shield;
                        break;
                    case "d":
                        offhand = Equipped.OffHand.Dagger;
                        break;
                    case "n":
                        offhand = Equipped.OffHand.None;
                        break;
        }
        equipment = new Equipped(main, offhand);
        level = Integer.parseInt(String.valueOf(elements.get(1).charAt(0)));
        switch(elements.get(1).charAt(1))
        {
            case 'r':
                updateArmor(Armors.Robes, stats.getAdjusted());
                break;
            case 'l':
                updateArmor(Armors.Leather, stats.getAdjusted());
                break;
            case 'c':
                updateArmor(Armors.Chain, stats.getAdjusted());
                break;
            case 'p':
                updateArmor(Armors.Plate, stats.getAdjusted());
                break;
        }
        health = Integer.parseInt(elements.get(8));
        }
        catch (Exception e)
        {
            System.out.println("Could not redeem player key.");
        }
    }

    public void levelUp(Scanner s)
    {
        level++;
        System.out.println(name + " leveled up! All stats increase by 1.");
        System.out.println(name + " is now level " + level);
        stats.levelSTR(1); stats.levelDEX(1); stats.levelCON(1);
        stats.levelINT(1); stats.levelWIS(1); stats.levelCHA(1);

        System.out.println("Which stat would you like to increase further? (STR, DEX, CON, INT, WIS, CHA)");
        String line = s.nextLine();
        boolean increased = false;
        while(!increased)
        {
        switch(line.toUpperCase())
        {
            case "STR":
                stats.levelSTR(2);
                increased = true;
                break;
            case "DEX":
                stats.levelDEX(2);
                increased = true;
                break;
            case "CON":
                stats.levelCON(2);
                increased = true;
                break;
            case "INT":
                stats.levelINT(2);
                increased = true;
                break;
            case "WIS":
                stats.levelWIS(2);
                increased = true;
                break;
            case "CHA":
                stats.levelCHA(2);
                increased = true;
                break;
            default:
                System.out.println("Unknown stat.");
        }
        health += level + (stats.CON()/4);
        stats.normalizeAdjusted();
        updateArmor(armor, stats.getAdjusted());
        } 
        
    }


    public void damage(int dmg)
    {
        System.out.println(name + " took " + dmg + " damage!");
        health -= dmg;
        if(health <= 0)
        {
            kill();
        }
    }
    public void kill()
    {
        System.out.println(name + " has died!");
        Runner.gameOver();
    }


    public void setMaxHealth(int max)
    {
        maxhealth = max;
        health = maxhealth;
    }
    public int getMaxHealth()
    {
        return maxhealth;
    }
    public int getHealth()
    {
        return health;
    }
    public int getAC()
    {
        return ac;
    }

    public Equipped getEquipped()
    {
        return equipment;
    }
    public void equip(Equipped newEquip)
    {
        equipment = newEquip;
        if(equipment.offhand() == Equipped.OffHand.Shield)
        {
            ac += 2;
        }
    }

    public Armors getArmor()
    {
        return armor;
    }
    public void updateArmor(Armors armor, int[] adjStats)
    {
        this.armor = armor;
        switch(armor)
        {
            case Armors.Robes:
                adjStats[3] += 2;
                ac = 10 + adjStats[1]/4;
                break;
            case Armors.Leather:
                adjStats[1] += 2;
                ac = 11 + adjStats[1]/4;
                break;
            case Armors.Chain:
                ac = 13 + adjStats[2]/4;
                break;
            case Armors.Plate:
                adjStats[1] -= 2;
                ac = 16 + adjStats[2]/4;
                break;
        }
    }


    public void displayStats()
    {
        System.out.println(name + " STATS:");
        System.out.println(stats.toString());
    }


    public void generateKey()
    {
        playerKey = "P" + name;
        playerKey += "," + level;
        switch(armor)
        {
            case Armors.Robes:
                playerKey += 'r';
                break;
            case Armors.Leather:
                playerKey += 'l';
                break;
            case Armors.Chain:
                playerKey += 'c';
                break;
            case Armors.Plate:
                playerKey += 'p';
                break;
        }
        playerKey += "," + stats.STR() + "," + stats.DEX() + "," + stats.CON() + "," + stats.INT() + "," + stats.WIS() + "," + stats.CHA();
        playerKey += "," + health + ",";
        switch(equipment.main())
        {
            case Equipped.Weapons.Sword:
                playerKey += "s";
                break;
            case Equipped.Weapons.Greatsword:
                playerKey += "gs";
                break;
            case Equipped.Weapons.Rapier:
                playerKey += "r";
                break;
            case Equipped.Weapons.Mace:
                playerKey += "m";
                break;
            case Equipped.Weapons.Hammer:
                playerKey += "h";
                break;
            case Equipped.Weapons.Bow:
                playerKey += "b";
                break;
            case Equipped.Weapons.Quarterstaff:
                playerKey += "q";
                break;
            case Equipped.Weapons.Trident:
                playerKey += "t";
                break;
            case Equipped.Weapons.Spear:
                playerKey += "sp";
                break;
            case Equipped.Weapons.Whip:
                playerKey += "w";
                break;
        }
        switch(equipment.offhand())
        {
            case Equipped.OffHand.Shield:
                playerKey += ",s";
                break;
            case Equipped.OffHand.Dagger:
                playerKey += ",d";
                break;
            case null:
            case Equipped.OffHand.None:
                playerKey += ",n";
                break;
        }
    }
    public String getKey()
    {
        return playerKey;
    }


    @Override
    public String toString()
    {
        String str = "";
        str += "+~~~~~~~ " + name + " ~~~~~~~\n";
        str += "| LEVEL " + level + "\n";
        str += "| HP: " + health + "  AC: " + ac + "  Armor: " + armor + "\n";
        str += "| Main: " + equipment.main() + "  Offhand: " + equipment.offhand() + "\n";
        str += stats.toString();
        return str;
    }

}