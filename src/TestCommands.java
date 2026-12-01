public class TestCommands
{
    private static int ok = 0;
    private static int fail = 0;

    public static void main(String[] args)
    {
        Location hall = new Location("hall", "The entrance.");
        Location corridor = new Location("corridor", "A long corridor.");
        Location stairs = new Location("stairs", "Dark stairs.");
        Location office = new Location("office", "The professor's office.");
        Location basement = new Location("basement", "The cave.");
        Location lab = new Location("lab", "A lab.");

        hall.addExit("corridor", new Exit(corridor));
        corridor.addExit("hall", new Exit(hall));
        corridor.addExit("stairs", new Exit(stairs));
        stairs.addExit("corridor", new Exit(corridor));
        stairs.addExit("office", new LockedExit(office, "badge"));
        stairs.addExit("basement", new Exit(basement));
        basement.addExit("lab", new CodeExit(lab, "2424"));

        Game game = new Game(new Hero(hall));
        game.addCommand("CODE", new CodeCommand());

        check(game, "", false);
        check(game, "DANCE", true);
        check(game, "GO", true);
        check(game, "GO kitchen", true);
        check(game, "go CORRIDOR", false);
        checkTrue("on est dans corridor", game.getHero().getCurrentLocation() == corridor);
        check(game, "GO stairs", false);
        check(game, "GO office", true);
        checkTrue("toujours dans stairs", game.getHero().getCurrentLocation() == stairs);
        check(game, "GO basement", false);
        check(game, "GO lab", true);
        check(game, "CODE 1111", true);
        check(game, "CODE 2424", false);
        check(game, "GO lab", false);
        checkTrue("on est dans lab", game.getHero().getCurrentLocation() == lab);
        check(game, "HELP", false);
        check(game, "QUIT", false);

        System.out.println();
        System.out.println("OK: " + ok + "  FAIL: " + fail);
    }

    // lance la ligne et vérifie si une GameException est arrivée ou non
    private static void check(Game game, String ligne, boolean erreurAttendue)
    {
        System.out.println("> " + ligne);
        boolean erreur = false;
        try
        {
            game.handle(ligne);
        }
        catch (GameException e)
        {
            System.out.println(e.getMessage());
            erreur = true;
        }
        checkTrue("\"" + ligne + "\"", erreur == erreurAttendue);
    }

    private static void checkTrue(String nom, boolean condition)
    {
        if (condition)
        {
            ok++;
            System.out.println("   [OK] " + nom);
        }
        else
        {
            fail++;
            System.out.println("   [FAIL] " + nom);
        }
    }
}
