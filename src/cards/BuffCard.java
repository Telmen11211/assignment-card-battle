package cards;
import players.Player;
public class BuffCard extends Card {
    private int buff;
    public BuffCard(String name, int manaCost, Rarity rarity, int buff) {
        super(name, manaCost, rarity); this.buff = buff;
    }
    @Override
    public void play(Player user, Player target) throws InsufficientManaException {
        System.out.println("\n🛡️ BUFF: " + user.getName() + " gained " + buff + " shield!");
        user.heal(buff);
    }
}
