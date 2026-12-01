public class Enemy extends Character
{
    private final int damage;
    private final String favoriteItem;

    public Enemy(String name, int hp, String dialogue, int damage, String favoriteItem)
    {
        super(name, hp, dialogue);
        this.damage = damage;
        this.favoriteItem = favoriteItem;
    }

    @Override
    public int getDamage()
    {
        return this.damage;
    }

    @Override
    public boolean accept(Item item)
    {
        return this.favoriteItem.equals(item.getName());
    }
}
