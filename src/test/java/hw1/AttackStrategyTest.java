package hw1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class AttackStrategyTest {
    @Test
    public void creatAttack(){
        AttackStrategyImplementation attackTest = new AttackStrategyImplementation();
        for (int i = 0; i < 10; i++) {
            attackTest.add(i+1);            
        }

        assertTrue(!attackTest.isEmpty());

        for (int i = 0; i < 10; i++) {
            assertEquals(i+1, attackTest.remove());
        }

        assertTrue(attackTest.isEmpty());
    }

    @Test
    public void removeEmptyAttack(){
        AttackStrategyImplementation attackTest = new AttackStrategyImplementation();
        assertTrue(attackTest.isEmpty());
        Exception exception = assertThrows(Exception.class, () -> {
            attackTest.remove();
        });
        assertEquals("Attack strategy is empty!", exception.getMessage());
    }

    @Test
    public void addNonePositiveAttack(){
        AttackStrategyImplementation attackTest = new AttackStrategyImplementation();
        Exception exception = assertThrows(Exception.class, () -> {
            attackTest.add(0);
        });
        assertEquals("Attack power needs to be positive!", exception.getMessage());

        exception = assertThrows(Exception.class, () -> {
            attackTest.add(-10);
        });
        assertEquals("Attack power needs to be positive!", exception.getMessage());
    }
}
