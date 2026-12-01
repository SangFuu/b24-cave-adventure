public class Key extends Item
{

    public Key(String name, int volume)
    {
        super(name, volume);
    }

    // c'est LockedExit qui vérifie si le héros a la clé
    @Override
    public void use(Game game)
    {
        System.out.println("Keep it with you, doors open when you carry it.");
    }
}
