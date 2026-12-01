public class StinkyLocation extends Location
{
    private final int damage;

    public StinkyLocation(String name, String description, int damage)
    {
        super(name,description);
        this.damage = damage;
    }

    @Override
    public void onEnter(Hero h)
    {
        if (h.hasItem("mask"))
        {
            System.out.println("Luckily, your mask protects you.");
        }
        else
        {
            System.out.println("A disgusting smell grabs you by the throat... (-" + this.damage + " HP)");
            h.takeDamage(this.damage);
            System.out.println(h);
        }
    }


}
