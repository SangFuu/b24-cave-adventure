import java.util.*;

public class Game
{
    private final Hero hero;
    private final Map<String, Command> commands;
    private boolean running;

    public static final String EXAM_NAME = "exam";
    public static final String GUARD_NAME = "guard";

    private final Location hall;
    private boolean alarmRang;

    public Game(Hero hero)
    {
        this.hero = hero;
        this.hall = hero.getCurrentLocation();
        // TreeMap triée : HELP affiche les commandes par ordre alphabétique
        this.commands = new TreeMap<>();
        this.running = false;
        this.addCommand("GO", new GoCommand());
        this.addCommand("HELP", new HelpCommand());
        this.addCommand("QUIT", new QuitCommand());
        this.addCommand("TAKE", new TakeCommand());
        this.addCommand("DROP", new DropCommand());
        this.addCommand("INVENTORY", new InventoryCommand());
        this.addCommand("USE", new UseCommand());
        this.addCommand("LOOK", new LookCommand());
        this.addCommand("TALK", new TalkCommand());
        this.addCommand("ATTACK", new AttackCommand());
    }

    public Hero getHero()
    {
        return this.hero;
    }

    // toujours en majuscules : "go", "Go" et "GO" donnent la même clé
    public void addCommand(String name, Command c)
    {
        this.commands.put(name.toUpperCase(), c);
    }

    public void removeCommand(String name)
    {
        this.commands.remove(name.toUpperCase());
    }

    // lecture seule : personne ne peut faire getCommands().clear() de l'extérieur
    public Map<String, Command> getCommands()
    {
        return Collections.unmodifiableMap(this.commands);
    }

    public void stop()
    {
        this.running = false;
    }

    public void handle(String line) throws GameException
    {
        // pour lire les mots un par un, on utilise un Scanner sur la ligne à analyser
        // (Scanner est une classe de Java)
        Scanner mots = new Scanner(line);

        // on vérifie d'abord qu'il y a au moins 1 mot :
        // si la ligne est vide, il n'y a pas de mots, donc on ne fait rien
        if (!mots.hasNext())
        {
            return;
        }

        // sinon on déclare name, de type String,
        // afin qu'elle détienne une référence vers un objet String
        String name = mots.next().toUpperCase();

        // on stocke alors les autres mots dans une liste
        List<String> liste = new ArrayList<>();
        while (mots.hasNext())
        {
            liste.add(mots.next().toLowerCase());
        }

        // enfin, comme la méthode execute attend un tableau de String,
        // on transforme notre liste en tableau de la même taille
        String[] args = new String[liste.size()];
        for (int i = 0; i < args.length; i++)
        {
            args[i] = liste.get(i);
        }

        // les commandes sont rangées dans la Map,
        // donc on cherche avec le nom défini au-dessus
        Command c = this.commands.get(name);
        if (c == null)
        {
            throw new GameException("Unknown command: " + name + ". Type HELP.");
        }

        // la méthode execute reçoit la partie actuelle,
        // puis le tableau de String créé au-dessus
        c.execute(this, args);
    }

    public void run()
    {
        System.out.println("It is 7 pm and building B24 is almost empty. Tomorrow is the OOP exam and you have not studied at all.");
        System.out.println("Rumour has it the exam paper was left in the professor's office.");
        System.out.println("Your mission: get it and walk out through the hall.");
        System.out.println();
        this.hero.getCurrentLocation().showPicture();
        System.out.println(this.hero.getCurrentLocation());

        Scanner clavier = new Scanner(System.in);
        this.running = true;
        while (this.running)
        {
            System.out.println();
            System.out.println(this.hero + "   Commands: " + this.commands.keySet());
            System.out.print("> ");
            if (!clavier.hasNextLine())
            {
                break;
            }
            String ligne = clavier.nextLine();
            try
            {
                this.handle(ligne);
            }
            catch (GameException e)
            {
                System.out.println(e.getMessage());
            }
            if (this.running)
            {
                this.checkEvents();
            }
        }
        System.out.println("Thanks for playing.");
        PictureWindow.close();
    }

    private void checkEvents()
    {
        if (this.hero.isDead())
        {
            System.out.println("GAME OVER");
            this.stop();
            return;
        }

        if (!this.hero.hasItem(EXAM_NAME))
        {
            return;
        }

        if (!this.alarmRang)
        {
            Enemy guard = new Enemy(GUARD_NAME, 30, "Stop! Nobody leaves this building!", 6, "coffee");
            this.hall.addCharacter(guard);
            this.alarmRang = true;
            System.out.println("ALARM! The guard is now standing in the hall.");
        }

        if (this.hero.getCurrentLocation() == this.hall
            && this.hall.getCharacter(GUARD_NAME) == null)
        {
            System.out.println("You got the exam paper! YOU WIN");
            this.stop();
        }
    }
}
