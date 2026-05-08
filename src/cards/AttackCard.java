package cards;
import players.Player;
public class AttackCard extends Card {
    private int damage;
    public AttackCard(String name, int manaCost, Rarity rarity, int damage) {
        super(name, manaCost, rarity); this.damage = damage;
    }
    @Override
    public void play(Player user, Player target) throws InsufficientManaException {
        System.out.println("\n🔥 ATTACK: " + user.getName() + " used " + getName() + "!");
        target.takeDamage(damage);
    }
}
