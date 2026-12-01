public abstract class Character
{
    private final String name;
    private int hp;
    private final String dialogue;

    public Character(String name, int hp, String dialogue)
    {
        this.name = name;
        this.hp = Math.max(0, hp);
        this.dialogue = dialogue;
    }

    public String getName()
    {
        return this.name;
    }

    public String getDialogue()
    {
        return this.dialogue;
    }

    public int getHp()
    {
        return this.hp;
    }

    public boolean isDead()
    {
        return this.hp == 0;
    }

    public void takeDamage(int damage)
    {
        this.hp = Math.max(0, this.hp - Math.max(0, damage));
    }

    public void interact(Hero hero)
    {
        System.out.println(this.name + ": " + this.getDialogue());
    }

    public boolean accept(Item item)
    {
        return false;
    }

    // par défaut on peut se battre ; le doctorant refuse (Npc)
    public boolean canBeAttacked()
    {
        return true;
    }

    public int getDamage()
    {
        return 0;
    }

    @Override
    public String toString()
    {
        return this.name;
    }
}
