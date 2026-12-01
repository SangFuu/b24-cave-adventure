public class SpellItem extends Item
{
    private final Spell spell;

    public SpellItem(String name, int volume, Spell spell)
    {
        super(name, volume);
        this.spell = spell;
    }

    @Override
    public void use(Game game)
    {
        this.spell.cast(game);
        game.getHero().removeItem(this.getName());
    }
}
