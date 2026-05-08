package cards;
import players.Player;
public abstract class Card {
    private String name;
    private int manaCost;
    private Rarity rarity;
    public Card(String name, int manaCost, Rarity rarity) {
        this.name = name; this.manaCost = manaCost; this.rarity = rarity;
    }
    public abstract void play(Player user, Player target) throws InsufficientManaException;
    public String getName() { return name; }
    public int getManaCost() { return manaCost; }
}
