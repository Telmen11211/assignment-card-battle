package players;
import cards.*;
import io.*;
public class HumanPlayer extends Player {
    private final InputReader reader = new InputReader();
    private final ConsoleRenderer renderer = new ConsoleRenderer();
    public HumanPlayer(String name, int health, int mana) { super(name, health, mana); }
    @Override
    public void takeTurn(Player opponent) {
        renderer.renderHand(this);
        int choice = reader.getIntInput("Choose card (0 to skip): ", 0, getHand().size());
        if (choice == 0) return;
        Card selected = getHand().get(choice - 1);
        try {
            if (selected.getManaCost() > getMana()) throw new InsufficientManaException("No Mana!");
            selected.play(this, opponent);
            useMana(selected.getManaCost());
            getHand().remove(choice - 1);
        } catch (InsufficientManaException e) {
            System.out.println("⚠️ " + e.getMessage());
            takeTurn(opponent);
        }
    }
}
