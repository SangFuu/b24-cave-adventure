public class Npc extends Character
{
    public Npc(String name, String dialogue)
    {
        super(name, 1, dialogue);
    }

    @Override
    public boolean canBeAttacked()
    {
        return false;
    }
}
