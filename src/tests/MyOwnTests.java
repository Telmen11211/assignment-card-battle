package tests;

import cards.*;
import players.*;
import org.junit.Test;
import static org.junit.Assert.*;

public class MyOwnTests {
    @Test
    public void testAttackDamage() throws InsufficientManaException {
        Player hero = new HumanPlayer("Hero", 30, 10);
        Player boss = new AIPlayer("Boss", 30, 10);
        AttackCard strike = new AttackCard("Strike", 1, Rarity.COMMON, 5);

        strike.play(hero, boss);
        assertEquals(25, boss.getHealth());
    }

    @Test
    public void testHeal() throws InsufficientManaException {
        Player hero = new HumanPlayer("Hero", 10, 10);
        HealCard bless = new HealCard("Bless", 1, Rarity.COMMON, 5);

        bless.play(hero, hero);
        assertEquals(15, hero.getHealth());
    }
}
