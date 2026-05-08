package cards;
import players.Player;
public class HealCard extends Card {
    private final int heal;
    public HealCard(String name, int manaCost, Rarity rarity, int heal) {
        super(name, manaCost, rarity); this.heal = heal;
    }
    @Override
    public void play(Player user, Player target) throws InsufficientManaException {
        System.out.println("\n✨ HEAL: " + user.getName() + " used " + getName() + "!");
        user.heal(heal);
    }
}
