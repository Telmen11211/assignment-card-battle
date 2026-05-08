package io;

import cards.Card;
import players.Player;

public class ConsoleRenderer {

    // Figma дээрх wireframe-тэй ижил Main Menu
    public void renderMainMenu() {
        System.out.println("\n+---------------------------------------+");
        System.out.println("|                                       |");
        System.out.println("|    [X] MYTHIC CARD BATTLE: AWAKEN [X] |");
        System.out.println("|                                       |");
        System.out.println("|           1. NEW GAME                 |");
        System.out.println("|           2. LOAD GAME                |");
        System.out.println("|           3. EXIT                     |");
        System.out.println("|                                       |");
        System.out.println("|    (Use numbers 1-3 to select)        |");
        System.out.println("+---------------------------------------+");
    }

    public void renderState(Player human, Player ai) {
        System.out.println("\n==========================================");
        System.out.println("👺 " + Messages.get("enemy_turn").replace("---", "").trim() + ": " + ai.getName() + " [HP: " + renderHP(ai.getHealth()) + " " + ai.getHealth() + "/30]");
        System.out.println("------------------------------------------");
        System.out.println("\n          ( ⚔️ ТУЛААНЫ ТАЛБАР ⚔️ )          \n");
        System.out.println("------------------------------------------");
        System.out.println("👤 " + Messages.get("your_turn").replace("---", "").trim() + ": " + human.getName() + " [HP: " + renderHP(human.getHealth()) + " " + human.getHealth() + "/30]");
        System.out.println("💠 МАНА: " + human.getMana() + "/10");
        System.out.println("==========================================");
    }

    private String renderHP(int hp) {
        StringBuilder bar = new StringBuilder("[");
        int filled = Math.max(0, hp / 3);
        for (int i = 0; i < 10; i++) {
            if (i < filled) bar.append("█");
            else bar.append("░");
        }
        bar.append("]");
        return bar.toString();
    }

    public void renderHand(Player player) {
        System.out.println("\n--- " + Messages.get("hand") + " ---");
        for (int i = 0; i < player.getHand().size(); i++) {
            Card c = player.getHand().get(i);
            System.out.println((i + 1) + ". " + c.getName() + " (Cost: " + c.getManaCost() + ")");
        }
        System.out.println("0. " + (Messages.get("welcome").contains("WELCOME") ? "Skip Turn" : "Ээлжээ алгасах"));
    }

    public void animateEffect(String type) {
        try {
            if (type.equals("ATTACK")) {
                System.out.println("\n   (💥 BOOM 💥)");
            } else if (type.equals("HEAL")) {
                System.out.println("\n   [✨ RECOVERED ✨]");
            }
            Thread.sleep(400);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
