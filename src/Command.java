public interface Command
{
    void execute(Game game, String[] args) throws GameException;

    String getDescription();
}
