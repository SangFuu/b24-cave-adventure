public class QuitCommand implements Command
{
    @Override
    public void execute(Game game, String [] args)
    {
        System.out.println("You give up on the exam paper and go home.");
        game.stop();
    }
    @Override
    public String getDescription()
    {
        return "QUIT : leave the game";
    }
}
