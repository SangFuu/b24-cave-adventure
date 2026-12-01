import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

public class Location
{
    private final String name;
    private final String description;
    private final Map<String, Exit> exits;
    private final List<Item> items;
    private final List<Character> characters;

    public Location(String name, String description)
    {
        this.name = name;
        this.description = description;
        this.exits = new HashMap<>();
        this.items = new ArrayList<>();
        this.characters = new ArrayList<>();
    }

    public String getName()
    {
        return this.name;
    }

    public String getDescription()
    {
        return this.description;
    }

    // clé = nom du lieu voisin (celui tapé après GO)
    public void addExit(String neighbourName, Exit exit)
    {
        this.exits.put(neighbourName, exit);
    }

    public Exit getExit(String neighbourName)
    {
        return this.exits.get(neighbourName);
    }

    public Map<String, Exit> getExits()
    {
        return this.exits;
    }

    @Override
    public String toString()
    {
        return this.name + " : " + this.description + "\nExits: " + this.exits.keySet()
            + "\nItems: " + this.items + "\nCharacters: " + this.characters;
    }

    public void addItem(Item i)
    {
        this.items.add(i);
    }

    public Item takeItem(String name)
    {
        for (Item item : this.items)
        {
            if (item.getName().equals(name))
            {
                this.items.remove(item);
                return item;
            }
        }
        return null;
    }

    public List<Item> getItems()
    {
        return this.items;
    }

    public void onEnter(Hero h)
    {

    }

    public void addCharacter(Character c)
    {
        this.characters.add(c);
    }

    public Character getCharacter(String name)
    {
        for (Character c : this.characters)
        {
            if (c.getName().equals(name))
            {
                return c;
            }
        }
        return null;
    }

    public void removeCharacter(String name)
    {
        Character c = this.getCharacter(name);
        if (c != null)
        {
            this.characters.remove(c);
        }
    }

    // affiche la photo du lieu dans la fenêtre (images/<nom>.png)
    public void showPicture()
    {
        PictureWindow.show(this.name);
    }
}
