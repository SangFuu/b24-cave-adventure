public class LockedExit extends Exit
{
    private final String keyName;

    public LockedExit(Location destination, String keyName)
    {
        super(destination);
        this.keyName = keyName;
    }

    // la porte vérifie elle-même le sac du héros : pas d'état à gérer
    @Override
    public boolean canCross(Hero h)
    {
        return h.hasItem(this.keyName);
    }

    @Override
    public String getBlockedMessage()
    {
        return "It is locked. You need: " + this.keyName + ".";
    }
}
