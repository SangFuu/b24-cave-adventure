public class GoCommand implements Command
{
    @Override
    public void execute(Game game, String[] args) throws GameException
    {
        if (args.length != 1)
        {
            throw new GameException("Go where?");
        }
        Hero hero = game.getHero();
        Exit exit = hero.getCurrentLocation().getExit(args[0]);
        if (exit == null)
        {
            throw new GameException("You cannot go there from here.");
        }
        if (!exit.canCross(hero))
        {
            throw new GameException(exit.getBlockedMessage());
        }
        Location destination = exit.getDestination();
        hero.setCurrentLocation(destination);
        destination.showPicture();
        System.out.println(destination);
        destination.onEnter(hero);
    }

    @Override
    public String getDescription()
    {
        return "GO <place> : move to a neighbouring place";
    }
}
