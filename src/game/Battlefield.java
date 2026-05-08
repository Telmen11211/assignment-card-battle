package game;
import players.Player;

public class Battlefield {
    public void displayStatus(Player p1, Player p2) {
        System.out.println("--- Battlefield Status ---");
        System.out.println(p1.getName() + " HP: " + p1.getHealth());
        System.out.println(p2.getName() + " HP: " + p2.getHealth());
    }
}
