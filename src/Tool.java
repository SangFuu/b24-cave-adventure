public class Tool extends Item
{
    private final String message;

    public Tool(String name, int volume, String message)
    {
        super(name, volume);
        this.message = message;
    }

    @Override
    public void use(Game game)
    {
        System.out.println(this.message);
    }
}
