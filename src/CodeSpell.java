public class CodeSpell implements Spell
{
    @Override
    public void cast(Game game)
    {
        System.out.println("The post-it says: " + Main.SECRET_CODE + ". You can now use CODE.");
        game.addCommand("CODE", new CodeCommand());
    }
}
