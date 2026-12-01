public class Hero
{
    public static final int MAX_HP = 20;
    public static final int BASE_DAMAGE = 4;

    private int hp;
    private final Bag bag;
    private Location currentLocation;


    public Hero(Location start)
    {
        this.hp = MAX_HP;
        this.currentLocation = start;
        this.bag = new Bag("bag", 0, Bag.DEFAULT_CAPACITY);
    }

    public void heal(int n)
    {
        if ( (this.hp + n) > MAX_HP)
        {
            this.hp = MAX_HP;
        }
        else
        {
            this.hp = this.hp+n;
        }
    }

    public void takeDamage(int n)
    {
        if ( (this.hp - n) < 0)
        {
            this.hp = 0;
        }
        else
        {
        this.hp = this.hp - n;
        }
    }

    public boolean isDead()
    {
        if (this.hp == 0)
        {
            return true;
        }
        return false;
    }

    public int getHp()
    {
        return this.hp;
    }

    public Location getCurrentLocation()
    {
        return this.currentLocation;
    }

    public void setCurrentLocation(Location l)
    {
        this.currentLocation = l;
    }

    public boolean addItem(Item i)
    {
        return this.bag.add(i);
    }

    public Item removeItem(String name)
    {
        return this.bag.remove(name);
    }

    public Item getItem(String name)
    {
        return this.bag.get(name);
    }

    public boolean hasItem(String name)
    {
        return this.bag.contains(name);
    }

    public void showInventory()
    {
        System.out.println(this.bag);
    }

    public int getAttackDamage()
    {
        return BASE_DAMAGE + this.bag.getTotalDamageBonus();
    }

    @Override
    public String toString()
    {
        return "HP : " + this.hp + "/" + MAX_HP;
    }
}


