public class InventoryCommand implements Command
{
    @Override
    public void execute(Game game, String[] args)
    {
        System.out.println(game.getHero());
        game.getHero().showInventory();
    }

    @Override
    public String getDescription()
    {
        return "INVENTORY : show your HP and your bag";
    }
}
