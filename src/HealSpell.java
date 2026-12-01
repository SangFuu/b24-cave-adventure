public class HealSpell implements Spell
{
    @Override
    public void cast(Game game)
    {
        System.out.println("You drink the Red Bull. You can now use HEAL once.");
        game.addCommand("HEAL", new HealCommand());
    }
}
