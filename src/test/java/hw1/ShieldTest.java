package hw1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class ShieldTest {
    @Test
    public void creatShield(){
        ShieldImplement shield = new ShieldImplement();
        int sum = 0;
        for (int i = 1; i < 10; i++) {
            shield.AddShield(i);
            sum += i;
            assertEquals(sum, shield.get_sum_power());
            assertEquals(i, shield.get_num_shields());
        }

        assertEquals(sum, shield.get_sum_power());
        assertEquals(9, shield.get_num_shields());

        for (int i = 9; i > 0; i--) {
            //assertEquals(i, shield.get_num_shields());
            assertEquals(i, shield.RemoveShield());
        }
        assertEquals(0, shield.get_sum_power());
        assertEquals(0, shield.get_num_shields());
    }

    @Test
    public void removeEmptyShield(){
        ShieldImplement shield = new ShieldImplement();
        assertTrue(shield.isEmpty());
        Exception exception = assertThrows(Exception.class, () -> {
            shield.RemoveShield();
        });
        assertEquals("Shield is empty!", exception.getMessage());
        assertTrue(shield.isEmpty());
        assertEquals(0, shield.get_sum_power());
        assertEquals(0, shield.get_num_shields());
    }

    @Test
    public void addNonePositiveAttack(){
        ShieldImplement shield = new ShieldImplement();

        Exception exception = assertThrows(Exception.class, () -> {
            shield.AddShield(0);
        });
        assertEquals("Shield power needs to be positive!", exception.getMessage());
        assertTrue(shield.isEmpty());
        assertEquals(0, shield.get_sum_power());
        assertEquals(0, shield.get_num_shields());

        exception = assertThrows(Exception.class, () -> {
            shield.AddShield(-1);
        });
        assertEquals("Shield power needs to be positive!", exception.getMessage());
        assertTrue(shield.isEmpty());
        assertEquals(0, shield.get_sum_power());
        assertEquals(0, shield.get_num_shields());
    }
}
