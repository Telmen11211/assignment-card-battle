package cards;
import players.Player;

public class CreatureCard extends Card {
    private final int attack;

    public CreatureCard(String name, int manaCost, Rarity rarity, int attack, int health) {
        super(name, manaCost, rarity);
        this.attack = attack;
    }

    @Override
    public void play(Player user, Player target) throws InsufficientManaException {
        if (user.getMana() < getManaCost()) {
            throw new InsufficientManaException("Not enough mana to summon creature!");
        }
        System.out.println("\n🐾 SUMMON: " + user.getName() + " summoned " + getName() + " (ATK: " + attack + ")!");
        target.takeDamage(attack); // Одоохондоо summon хийнгүүт шууд довтолно
    }
}
