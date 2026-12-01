public class DropCommand implements Command
{
    @Override
    public void execute(Game game, String[] args) throws GameException
    {
        if (args.length != 1)
        {
            throw new GameException("Drop what?");
        }
        Hero hero = game.getHero();
        Item item = hero.removeItem(args[0]);
        if (item == null)
        {
            throw new GameException("You don't have " + args[0] + ".");
        }
        hero.getCurrentLocation().addItem(item);
        System.out.println("You drop the " + item + ".");
    }

    @Override
    public String getDescription()
    {
        return "DROP <item> : put an item on the floor";
    }
}
