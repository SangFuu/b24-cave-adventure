public class HealCommand implements Command
{
    public static final int HEAL_POINTS = 15;

    @Override
    public void execute(Game game, String[] args) throws GameException
    {
        if (args.length != 0)
        {
            throw new GameException("Usage: HEAL");
        }

        game.getHero().heal(HEAL_POINTS);
        System.out.println("You feel better (+" + HEAL_POINTS + " HP).");
        System.out.println(game.getHero());
        game.removeCommand("HEAL");
    }

    @Override
    public String getDescription()
    {
        return "HEAL : restore up to " + HEAL_POINTS + " HP once";
    }
}
