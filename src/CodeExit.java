public class CodeExit extends Exit
{
    private final String secretCode;
    private boolean locked;

    public CodeExit(Location destination, String secretCode)
    {
        super(destination);
        this.secretCode = secretCode;
        this.locked = true;
    }

    @Override
    public boolean canCross(Hero h)
    {
        return !this.locked;
    }

    @Override
    public String getBlockedMessage()
    {
        return "A keypad blocks the door. You need a 4-digit code.";
    }

    // une fois le bon code tapé, la porte reste ouverte
    @Override
    public boolean enterCode(String code)
    {
        if (this.secretCode.equals(code))
        {
            this.locked = false;
        }
        return !this.locked;
    }
}
