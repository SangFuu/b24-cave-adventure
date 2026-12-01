import java.util.Map;

public class CodeCommand implements Command
{
    @Override
    public void execute(Game game, String[] args) throws GameException
    {
        if (args.length != 1)
        {
            throw new GameException("Usage: CODE <number>");
        }
        Location here = game.getHero().getCurrentLocation();
        boolean opened = false;
        for (Map.Entry<String, Exit> e : here.getExits().entrySet())
        {
            if (e.getValue().enterCode(args[0]))
            {
                System.out.println("Click! The door to " + e.getKey() + " is open.");
                opened = true;
            }
        }
        if (!opened)
        {
            throw new GameException("Wrong code.");
        }
    }

    @Override
    public String getDescription()
    {
        return "CODE <number> : type a code on a keypad";
    }
}
