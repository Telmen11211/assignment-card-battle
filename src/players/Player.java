package players;
import cards.Card;
import java.util.ArrayList;
import java.util.List;
public abstract class Player {
    private final String name;
    private int health, mana;
    private final List<Card> hand = new ArrayList<>();
    public Player(String name, int health, int mana) {
        this.name = name; this.health = health; this.mana = mana;
    }
    public abstract void takeTurn(Player opponent);
    public void takeDamage(int amt) { health = Math.max(0, health - amt); }
    public void heal(int amt) { health = Math.min(30, health + amt); }
    public void useMana(int amt) { mana -= amt; }
    public String getName() { return name; }
    public int getHealth() { return health; }
    public int getMana() { return mana; }
    public void setMana(int mana) { this.mana = mana; }
    public List<Card> getHand() { return hand; }
}
