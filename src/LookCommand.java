public class LookCommand implements Command
{
    @Override
    public void execute(Game game, String[] args)
    {
        Hero hero = game.getHero();
        Location here = hero.getCurrentLocation();
        if (args.length == 0)
        {
            System.out.println(here);
            return;
        }
        for (String name : args)
        {
            Character c = here.getCharacter(name);
            if (hero.hasItem(name))
            {
                System.out.println(name + ": in your bag.");
            }
            else if (this.isOnFloor(here, name))
            {
                System.out.println(name + ": on the floor.");
            }
            else if (c != null)
            {
                System.out.println(c);
            }
            else
            {
                System.out.println("You see no " + name + " here.");
            }
        }
    }

    // vrai si un objet de ce nom est posé par terre dans le lieu
    private boolean isOnFloor(Location here, String name)
    {
        for (Item i : here.getItems())
        {
            if (i.getName().equals(name))
            {
                return true;
            }
        }
        return false;
    }

    @Override
    public String getDescription()
    {
        return "LOOK [names] : look around, or at items and people";
    }
}
