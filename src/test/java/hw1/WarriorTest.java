package hw1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class WarriorTest {
    @Test
    public void warriorWithEmptyShield(){
        //Since we define warrior fail when remaining shield power is zero. The in here the warrior is always fail.

        WarriorImplementation w1 = new WarriorImplementation();
        assertFalse(w1.alive());
        assertEquals(0, w1.shields());
        assertEquals(0, w1.remainingPower());

        //Zero attack
        AttackStrategyImplementation attack = new AttackStrategyImplementation();
        assertTrue(attack.isEmpty());
        assertFalse(w1.repel(attack));
        assertFalse(w1.alive());

        //Non-zero attack
        attack.add(10);
        assertTrue(!attack.isEmpty());
        assertEquals(0, w1.shields());
        assertEquals(0, w1.remainingPower());
        assertFalse(w1.repel(attack));
        assertFalse(w1.alive());
    }

    @Test
    public void warriorAddNonPositiveShield(){
        WarriorImplementation w1 = new WarriorImplementation();
        Exception exception = assertThrows(Exception.class, () -> {
            w1.addShield(0);
        });
        assertEquals("Shield power needs to be positive!", exception.getMessage());
        assertEquals(0, w1.shields());
        assertEquals(0, w1.remainingPower());

        exception = assertThrows(Exception.class, () -> {
            w1.addShield(-1);
        });
        assertEquals("Shield power needs to be positive!", exception.getMessage());
        assertEquals(0, w1.shields());
        assertEquals(0, w1.remainingPower());
    }

    @Test
    public void repel_AttackStrategy(){
        AttackStrategyImplementation attack = new AttackStrategyImplementation();

        //Empty attackStrategy
        assertTrue(attack.isEmpty());
        WarriorImplementation w1 = new WarriorImplementation();
        w1.addShield(50);
        w1.addShield(75);
        w1.addShield(100);
        assertEquals(3, w1.shields());
        assertTrue(w1.alive());
        assertTrue(w1.repel(attack));
        
        //attackStrategy < shield
        attack.add(30);
        attack.add(40);
        attack.add(30);
        attack.add(60);
        assertTrue(!attack.isEmpty());
        
        assertTrue(w1.repel(attack));
        assertEquals(2,w1.shields());
        assertEquals(65, w1.remainingPower());

        //attackStrategy = shield
        attack.add(20);
        attack.add(45);
        assertTrue(!attack.isEmpty());

        assertFalse(w1.repel(attack));
        assertFalse(w1.alive());
        assertEquals(0, w1.shields());
        assertEquals(0, w1.remainingPower());

        //attackStrategy > shield
        attack.add(45);
        w1.addShield(5);
        assertFalse(attack.isEmpty());
        assertTrue(w1.alive());

        assertFalse(w1.repel(attack));
        assertFalse(w1.alive());
        assertEquals(0, w1.shields());
        assertEquals(0, w1.remainingPower());

    }

    @Test
    public void warriorAttackEqualShield(){
        AttackStrategyImplementation attack = new AttackStrategyImplementation();
        attack.add(30);
        attack.add(40);
        attack.add(30);
        WarriorImplementation w1 = new WarriorImplementation();
        w1.addShield(30);
        w1.addShield(40);
        w1.addShield(30);

        assertFalse(w1.repel(attack));
        assertFalse(w1.alive());
    }

    @Test
    public void testRepel_Int(){
        WarriorImplementation w1 = new WarriorImplementation();

        //for empty shield
        assertEquals(0, w1.shields());
        assertFalse(w1.repel(10));

        //for non_empty shield and attack < shield
        w1.addShield(30);
        w1.addShield(40);
        w1.addShield(30);

        assertEquals(100, w1.remainingPower());
        assertTrue(w1.repel(10));
        assertEquals(90, w1.remainingPower());
        assertTrue(w1.alive());

        //for non_empty shield and attack == shield
        assertFalse(w1.repel(90));
        assertEquals(0, w1.remainingPower());
        assertFalse(w1.alive());

        //for non_empty shield and attack > shield
        w1.addShield(30);
        assertFalse(w1.repel(90));
        assertEquals(0, w1.remainingPower());
        assertFalse(w1.alive());

        //for negative attack
        Exception exception = assertThrows(Exception.class, () -> {
            w1.repel(-10);
        });
        assertEquals("Attack power needs to be non-negative!", exception.getMessage());
    }
}