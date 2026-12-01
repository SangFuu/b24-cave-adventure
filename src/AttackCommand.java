public class AttackCommand implements Command
{
    @Override
    public void execute(Game game, String[] args) throws GameException
    {
        if (args.length != 1)
        {
            throw new GameException("Attack whom?");
        }

        Hero hero = game.getHero();
        Location here = hero.getCurrentLocation();
        Character target = here.getCharacter(args[0]);
        if (target == null)
        {
            throw new GameException("There is nobody called " + args[0] + " here.");
        }

        if (!target.canBeAttacked())
        {
            throw new GameException("The " + target.getName() + " does not want to fight.");
        }

        int damage = hero.getAttackDamage();
        target.takeDamage(damage);
        System.out.println("You hit the " + target.getName() + " for " + damage + " damage.");

        if (target.isDead())
        {
            here.removeCharacter(target.getName());
            System.out.println("The " + target.getName() + " is down!");
            return;
        }

        int retaliation = target.getDamage();
        if (retaliation > 0)
        {
            hero.takeDamage(retaliation);
            System.out.println("The " + target.getName()
                + " strikes back for " + retaliation + " damage.");
            System.out.println(hero);
        }
    }

    @Override
    public String getDescription()
    {
        return "ATTACK <name>: attack someone";
    }
}
