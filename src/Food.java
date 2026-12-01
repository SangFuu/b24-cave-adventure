public class Food extends Item
{
    private final int healPoints;

    public Food(String name, int volume, int healPoints)
    {
        super(name, volume);
        this.healPoints = healPoints;
    }

    public int getHealPoints()
    {
        return this.healPoints;
    }

    // consommé : on le retire du sac (pas de getBag, composition)
    @Override
    public void use(Game game)
    {
        game.getHero().heal(this.healPoints);
        System.out.println("You drink the " + getName() + " (+" + this.healPoints + " HP)");
        game.getHero().removeItem(getName());
    }
}
