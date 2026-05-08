package players;
import cards.*;
public class AIPlayer extends Player {
    public AIPlayer(String name, int health, int mana) { super(name, health, mana); }
    @Override
    public void takeTurn(Player opponent) {
        for (int i = 0; i < getHand().size(); i++) {
            Card c = getHand().get(i);
            if (c.getManaCost() <= getMana()) {
                try {
                    c.play(this, opponent);
                    useMana(c.getManaCost());
                    getHand().remove(i);
                    return;
                } catch (InsufficientManaException _) { }
            }
        }
        System.out.println("AI skipped turn.");
    }
}
