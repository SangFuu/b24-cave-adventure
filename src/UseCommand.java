public class UseCommand implements Command
{
    @Override
    public void execute(Game game, String[] args) throws GameException
    {
        if (args.length != 1 && args.length != 2)
        {
            throw new GameException("Use what?");
        }
        Hero hero = game.getHero();
        Item item = hero.getItem(args[0]);
        if (item == null)
        {
            throw new GameException("You don't have " + args[0] + ".");
        }
        if (args.length == 1)
        {
            item.use(game);
            return;
        }
        Location here = hero.getCurrentLocation();
        Character c = here.getCharacter(args[1]);
        if (c == null)
        {
            throw new GameException("There is no " + args[1] + " here.");
        }
        if (!c.accept(item))
        {
            throw new GameException("Nothing happens.");
        }
        hero.removeItem(args[0]);
        here.removeCharacter(args[1]);
        System.out.println("The " + c + " takes the " + item + " and walks away.");
    }

    @Override
    public String getDescription()
    {
        return "USE <item> [character] : use an item, or give it to someone";
    }
}
