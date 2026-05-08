package game;

import cards.*;
import players.*;
import io.*;

public class Game {
    private Player human;
    private Player ai;
    private Deck deck = new Deck();
    private ConsoleRenderer renderer = new ConsoleRenderer();
    private InputReader reader = new InputReader();
    private GameSaver saver = new GameSaver();
    private boolean isGameOver = false;

    public Game() {
        human = new HumanPlayer("Hero", 30, 1);
        ai = new AIPlayer("Boss", 30, 1);
        initializeDeck();
    }

    private void initializeDeck() {
        for (int i = 0; i < 5; i++) {
            deck.addCard(new AttackCard("Strike", 1, Rarity.COMMON, 5));
            deck.addCard(new AttackCard("Fireball", 3, Rarity.RARE, 9));
            deck.addCard(new HealCard("Bless", 2, Rarity.COMMON, 6));
            deck.addCard(new BuffCard("Shield", 1, Rarity.COMMON, 4));
            deck.addCard(new CreatureCard("Wolf", 2, Rarity.RARE, 4, 4));
        }
        deck.shuffle();
    }

    public void start() {
        // 1. Language Selection
        System.out.println("1. English | 2. Монгол");
        int lang = reader.getIntInput("> ", 1, 2);
        Messages.setLanguage(lang == 1 ? "EN" : "MN");

        // 2. MAIN MENU (Figma style)
        renderer.renderMainMenu();
        int mode = reader.getIntInput("> ", 1, 3);

        if (mode == 3) {
            System.out.println("Goodbye!");
            System.exit(0);
        }

        if (mode == 2) {
            int[] data = saver.loadGame();
            if (data != null) {
                System.out.println(">>> Game Data loaded successfully!");
            }
        }

        System.out.println("\n" + Messages.get("welcome"));

        // Setup initial hand
        for (int i = 0; i < 3; i++) {
            human.getHand().add(deck.drawCard());
            ai.getHand().add(deck.drawCard());
        }

        int turnCount = 1;
        while (!isGameOver) {
            human.setMana(Math.min(turnCount, 10));
            ai.setMana(Math.min(turnCount, 10));

            renderer.renderState(human, ai);
            System.out.println("\n" + Messages.get("your_turn"));
            human.takeTurn(ai);

            saver.saveGame(human.getHealth(), human.getMana(), ai.getHealth());

            checkWinCondition();
            if (isGameOver) break;

            System.out.println("\n" + Messages.get("enemy_turn"));
            ai.takeTurn(human);
            checkWinCondition();

            if (turnCount % 2 == 0) {
                Card hCard = deck.drawCard();
                Card aCard = deck.drawCard();
                if (hCard != null) human.getHand().add(hCard);
                if (aCard != null) ai.getHand().add(aCard);
            }
            turnCount++;
        }
    }

    private void checkWinCondition() {
        if (human.getHealth() <= 0) {
            renderer.renderState(human, ai);
            System.out.println(Messages.get("lose"));
            isGameOver = true;
        } else if (ai.getHealth() <= 0) {
            renderer.renderState(human, ai);
            System.out.println(Messages.get("win"));
            isGameOver = true;
        }
    }

    public static void main(String[] args) {
        new Game().start();
    }
}
