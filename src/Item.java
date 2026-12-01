public abstract class Item
{
    private final String name;
    private final int volume;

    public Item(String name, int volume)
    {
        this.name = name;
        this.volume = volume;
    }

    public String getName()
    {
        return this.name;
    }

    public int getVolume()
    {
        return this.volume;
    }

    // chaque objet a son propre effet : polymorphisme, pas d'instanceof
    public abstract void use(Game game);

    // seules les armes redéfinissent cette méthode
    public int getDamageBonus()
    {
        return 0;
    }

    @Override
    public String toString()
    {
        return this.name;
    }
}
