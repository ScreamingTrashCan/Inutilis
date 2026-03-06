import java.util.*;


public class Runner {

    public static Player player;

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        setupGame(s);
    }

    // ----------
    // Setup Game
    // ----------
    public static void setupGame(Scanner s)
    {
        System.out.println("+~~~~~~~~~~~ INTULIS ~~~~~~~~~~~+");
        System.out.println("| Load Game (l) OR New Game (n) |");
        String line = s.nextLine().toLowerCase();
        while(line != "n" || line != "l")
        {
        if(line.equals("n"))
        {
            createCharacter(s);
        }
        else if(line.equals("l"))
        {
            loadSave(s);
        }
        else {
            System.out.println("Unknown command.");
        }
        line = s.nextLine();
        }
    }

    // ----------------
    // Load a Save File
    // ----------------
    public static void loadSave(Scanner s)
    {
        System.out.println("Please input your save code:");
        String code = s.nextLine();
        ArrayList<String> codeParts = new ArrayList<String>();

        StringTokenizer st = new StringTokenizer(code, "$");
        while(st.hasMoreTokens())
        {
            codeParts.add(st.nextToken());
        }

        player = new Player(codeParts.get(0));
        
        betweenCombat(s);
    }

    // ------------------
    // Character Creation
    // ------------------
    public static void createCharacter(Scanner s)
    {
        System.out.println("--- WELCOME TO CHARACTER CREATION ---");
        System.out.println("Please input your character name:");
        String name = s.nextLine();
        player = null;
        while(Objects.isNull(player))
        {
            // Creating Stats
            System.out.println("Please input your character stats (STR, DEX, CON, INT, WIS, CHA) below and separate numbers by a space.\nAdd total stats up to 65.");
            String line = s.nextLine();
            ArrayList<Integer> cores = new ArrayList<Integer>();
            StringTokenizer st = new StringTokenizer(line, " ");
            boolean errorthrown = false;
            while(st.hasMoreTokens())
            {
                try
                {
                    cores.add((Integer)Integer.parseInt(st.nextToken()));
                }
                catch (Exception e)
                {
                    System.out.println("Error: Not a number entered for one or more stats.");
                    errorthrown = true;
                    break;
                }
            }
            int sum = 0;
            for (Integer integer : cores) {
                sum += integer;
            }
            if(sum != 65 && !errorthrown)
            {
                System.out.println("Error: Does not add up to 65. It was " + sum);
            }
            else if(cores.size() != 6 && !errorthrown)
            {
                System.out.println("Error: Was not 6 inputs.");
            }
            else if(!errorthrown) {
                player = new Player(new Statsheet((int)cores.get(0), (int)cores.get(1), (int)cores.get(2), (int)cores.get(3), (int)cores.get(4), (int)cores.get(5)), name);
            }
        }
        player.stats.normalizeAdjusted();
        // Setting Armor
        System.out.println("Which armor do you wear? Robes (r), Leather (l), Chain (c), or Plate (p)?");
        while(Objects.isNull(player.getArmor()))
        {
            String line = s.nextLine();
            switch(line)
            {
                case "r":
                    player.updateArmor(Armors.Robes, player.stats.getAdjusted());
                    break;
                case "l":
                    player.updateArmor(Armors.Leather, player.stats.getAdjusted());
                    break;
                case "c":
                    player.updateArmor(Armors.Chain, player.stats.getAdjusted());
                    break;
                case "p":
                    player.updateArmor(Armors.Plate, player.stats.getAdjusted());
                    break;
                default:
                    System.out.println("Unknown armor.");
                    break;
            }
        }
        // Setting Equipment
        System.out.println("Which main weapon will you wield? Choose from:");
        System.out.println("Sword (s), Greatsword (gs), Rapier (r), Mace (m), Hammer (h), Bow (b), Quarterstaff (q), Trident (t), Spear (sp), Whip (w)");
        Equipped.Weapons main = null;
        while(main == null)
        {
            String line = s.nextLine().toLowerCase();
            switch(line)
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
                default:
                    System.out.println("Unknown weapon.");
            }
        }
        Equipped.OffHand offhand = null;
        if(!Equipped.isTwoHandedWeapon(main))
        {
            System.out.println("Which offhand shall you wield? Choose from:");
            System.out.println("Shield (s), Dagger (d), or none (n)");
            while(offhand == null)
            {
                String line = s.nextLine().toLowerCase();
                switch(line)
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
                    default:
                        System.out.println("Unknown offhand.");
                }
            }
        }
        player.equip(new Equipped(main, offhand));
        // Setting Health
        System.out.println("Would you like to roll a d10 for health (d) or take average of 5? (a)");
        while(player.getHealth() == 0)
        {
            String line = s.nextLine().toLowerCase();
            if(line.equals("d"))
            {
                player.setMaxHealth(DiceRoller.rollDice("1d10", player.stats.CON()/4));
            }
            else if(line.equals("a"))
            {
                player.setMaxHealth(5 + player.stats.CON()/4);
            }
            else {
                System.out.println("Unknown command.");
            }
        }



        betweenCombat(s);
        
    }

    // -----------------
    // In-Between Combat
    // -----------------
    public static void betweenCombat(Scanner s)
    {

        System.out.println("Intermission! Please choose from the following:");
        System.out.println("  >next\n  >playerinfo\n  >getkey\n  >exit");
        boolean done = false;
        while(!done)
        {
            System.out.println("Please input an action:");
            String line = s.nextLine();
            switch(line.toLowerCase())
            {
                case "next":
                    // Begin next combat
                    break;
                case "playerinfo":
                    // Get Info about Player
                    System.out.println(player.toString());
                    break;
                case "getkey":
                    // Get Save Key
                    System.out.println("Here is your save key: Save it somewhere!");
                    System.out.println(generateSaveKey());
                    break;
                case "exit":
                    // Quit Game
                    System.out.println("Thank you for playing!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Unknown command.");
                    break;
            }
        }
    }

    // ------------
    // Get Save Key
    // ------------
    public static String generateSaveKey()
    {
        String key = "";
        
        // Player Save
        player.generateKey();
        key += player.getKey();



        return key;        
    }


    // ---------
    // GAME OVER
    // ---------
    public static void gameOver()
    {
        System.out.println("GAME OVER.");
        System.exit(0);
    }


}