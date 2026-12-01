public class HelpCommand implements Command
{
    @Override
    public void execute (Game game,String[] args)
    {
        System.out.println("Available commands: ");
        for (Command c : game.getCommands().values())
        {
            System.out.println(" "+ c.getDescription());
        }
    }
    @Override
    public String getDescription()
    {
        return "HELP : show this list";
    }
}

