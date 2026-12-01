public class TestCharacters
{
    private static int ok;
    private static int fail;

    public static void main(String[] args) throws GameException
    {
        Enemy guard = new Enemy("guard", 30, "Stop!", 6, "coffee");

        check("le vigile accepte le cafe", guard.accept(new Food("coffee", 2, 10)));
        check("le vigile refuse le badge", !guard.accept(new Key("badge", 1)));

        guard.takeDamage(40);
        check("les PV du vigile restent a zero", guard.isDead() && guard.getHp() == 0);

        Npc phd = new Npc("phd", "Hello.");
        check("le doctorant ne riposte pas", phd.getDamage() == 0);

        Hero hero = new Hero(new Location("hall", "The entrance."));
        Game game = new Game(hero);

        check("CODE et HEAL sont absents au depart",
            !game.getCommands().containsKey("CODE") && !game.getCommands().containsKey("HEAL"));

        hero.addItem(new SpellItem("postit", 1, new CodeSpell()));
        game.handle("USE postit");
        check("le postit debloque CODE et disparait",
            game.getCommands().containsKey("CODE") && !hero.hasItem("postit"));

        hero.addItem(new SpellItem("redbull", 1, new HealSpell()));
        game.handle("USE redbull");
        check("le redbull debloque HEAL et disparait",
            game.getCommands().containsKey("HEAL") && !hero.hasItem("redbull"));

        hero.takeDamage(6);
        game.handle("HEAL");
        check("HEAL plafonne les PV a 20", hero.getHp() == Hero.MAX_HP);
        check("HEAL disparait apres usage", !game.getCommands().containsKey("HEAL"));

        System.out.println("OK: " + ok + "  FAIL: " + fail);
        if (fail > 0)
        {
            System.exit(1);
        }
    }

    private static void check(String name, boolean condition)
    {
        if (condition)
        {
            ok++;
            System.out.println("[OK] " + name);
        }
        else
        {
            fail++;
            System.out.println("[FAIL] " + name);
        }
    }
}
