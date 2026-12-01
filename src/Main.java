public class Main
{
    public static final String SECRET_CODE = "2424";

    public static void main(String[] args)
    {
        Location hall = new Location("hall", "The entrance of the B24. The exit is right behind you.");
        Location corridor = new Location("corridor", "A long corridor, the heart of the building.");
        Location cafeteria = new Location("cafeteria", "It smells like cold coffee.");
        Location amphitheater = new Location("amphitheater", "Empty seats. A PhD student is grading papers.");
        Location classroom = new Location("classroom", "Old computers. Something shines under a keyboard.");
        Location stairs = new Location("stairs", "Dark stairs. One step looks broken.");
        Location toilets = new StinkyLocation("toilets", "You'd rather not describe it.", 5);
        Location basement = new StinkyLocation("basement", "The cave of the B24. Damp, dark and stinky.", 5);
        Location lab = new Location("lab", "A research lab full of cables.");
        Location office = new Location("office", "The professor's office. The exam is on the desk!");

        // double sens
        link(hall, corridor);
        link(hall, cafeteria);
        link(corridor, amphitheater);
        link(corridor, classroom);
        link(corridor, stairs);
        link(corridor, toilets);

        // sens unique
        stairs.addExit("basement", new Exit(basement));
        lab.addExit("corridor", new Exit(corridor));

        // sorties spéciales (polymorphisme : le jeu ne fait que canCross)
        basement.addExit("lab", new CodeExit(lab, SECRET_CODE));
        stairs.addExit("office", new LockedExit(office, "badge"));
        office.addExit("stairs", new Exit(stairs));

        // objets posés dans les lieux
        classroom.addItem(new Key("badge", 1));
        cafeteria.addItem(new Food("coffee", 2, 10));
        toilets.addItem(new Tool("mask", 1, "You put the mask on. It smells a bit better, but not much."));
        lab.addItem(new Weapon("stapler", 3, 6));
        office.addItem(new Tool(Game.EXAM_NAME, 2,"The exam paper! Now get out of here before the guard notices."));

        amphitheater.addCharacter(new Npc("phd",
            "The badge is in the classroom. And the guard never says no to a coffee."));

        basement.addItem(new SpellItem("postit", 1, new CodeSpell()));
        lab.addItem(new SpellItem("redbull", 1, new HealSpell()));

        Game game = new Game(new Hero(hall));
        game.run();
    }

    private static void link(Location a, Location b)
    {
        a.addExit(b.getName(), new Exit(b));
        b.addExit(a.getName(), new Exit(a));
    }
}
