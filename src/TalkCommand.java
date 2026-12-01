public class TalkCommand implements Command
{
    @Override
    public void execute(Game game, String[] args) throws GameException
    {
        if (args.length != 1)
        {
            throw new GameException("Talk to whom?");
        }

        Hero hero = game.getHero();
        Character target = hero.getCurrentLocation().getCharacter(args[0]);
        if (target == null)
        {
            throw new GameException("There is nobody called " + args[0] + " here.");
        }

        target.interact(hero);
    }

    @Override
    public String getDescription()
    {
        return "TALK <name>: talk to someone";
    }
}
