public class TakeCommand implements Command
{
    @Override
    public void execute(Game game, String[] args) throws GameException
    {
        if (args.length != 1)
        {
            throw new GameException("Take what?");
        }
        Hero hero = game.getHero();
        Location here = hero.getCurrentLocation();
        Item item = here.takeItem(args[0]);
        if (item == null)
        {
            throw new GameException("There is no " + args[0] + " here.");
        }
        if (!hero.addItem(item))
        {
            here.addItem(item);
            throw new GameException("Your bag is full.");
        }
        System.out.println("You take the " + item + ".");
    }

    @Override
    public String getDescription()
    {
        return "TAKE <item> : pick up an item";
    }
}
