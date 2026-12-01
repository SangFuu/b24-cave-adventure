public class Weapon extends Item
{
    private final int damageBonus;

    public Weapon(String name, int volume, int damageBonus)
    {
        super(name, volume);
        this.damageBonus = damageBonus;
    }

    @Override
    public int getDamageBonus()
    {
        return this.damageBonus;
    }

    @Override
    public void use(Game game)
    {
        System.out.println("You raise the " + getName() + ". (+" + this.damageBonus + " damage)");
    }
}
