import java.util.ArrayList;
import java.util.List;

public class Bag extends Item
{
    public static final int DEFAULT_CAPACITY = 10;
    private final int maxVolume;
    private final List<Item> items;

    public Bag(String name, int volume, int maxVolume)
    {
        super(name, volume);
        this.maxVolume = maxVolume;
        this.items = new ArrayList<>();
    }

    private int usedVolume()
    {
        int total = 0;
        for (Item item : this.items)
        {
            total += item.getVolume();
        }
        return total;
    }

    public boolean add(Item i)
    {
        if (usedVolume() + i.getVolume() > this.maxVolume)
        {
            return false;
        }
        this.items.add(i);
        return true;
    }

    public Item get(String name)
    {
        for(Item item : this.items)
        {
            if (item.getName().equals(name))
            {
                return item;
            }
        }
        return null;
    }

    public Item remove(String name)
    {
        for(Item item : this.items)
        {
            if (item.getName().equals(name))
            {
                this.items.remove(item);
                return item;
            }
        }
        return null;
    }

    public boolean contains(String name)
    {
        for(Item item : this.items)
        {
            if (item.getName().equals(name))
            {
                return true;
            }
        }
        return false;
    }

    public int getTotalDamageBonus()
    {
        int totaldam = 0;
        for (Item item : this.items)
        {
            totaldam += item.getDamageBonus();
        }
        return totaldam;
    }


    @Override
    public void use(Game game)
    {
        System.out.println(getName() + " - Volume: " + usedVolume() + "/" + this.maxVolume);
    }

    @Override
    public String toString()
    {
        return getName() + "- Volume: " + usedVolume() + "/" + this.maxVolume;
    }
}
