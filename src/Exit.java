public class Exit
{
    private final Location destination;

    public Exit(Location destination)
    {
        this.destination = destination;
    }

    public Location getDestination()
    {
        return this.destination;
    }

    // sortie simple : toujours franchissable
    public boolean canCross(Hero h)
    {
        return true;
    }

    // message affiché quand canCross() renvoie false
    public String getBlockedMessage()
    {
        return "You cannot go this way.";
    }

    // commande CODE : ne fait rien sauf sur une CodeExit
    public boolean enterCode(String code)
    {
        return false;
    }

    @Override
    public String toString()
    {
        return "-> " + this.destination.getName();
    }
}
