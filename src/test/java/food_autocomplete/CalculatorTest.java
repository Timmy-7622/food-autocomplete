package food_autocomplete;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class CalculatorTest {

    // 引入 JUnit 5 的 @Test 註解。
    @Test
    void testAdd() {
        int result = 10 + 20;

        assertEquals(30, result);
    }

    @Test
    void testTicketCount() {
        int testTicketCount = 2;
        assertTrue(testTicketCount > 0);
    }

    @Test
    void testSeatStatus() {
        String status = "available";
        assertFalse(status.equals("sold"));
    }

    @Test
    void testMemberId() {
        Long memberId = 100L;
        assertNotNull(memberId);
    }

    @Test
    void testException() {
        assertThrows(ArithmeticException.class, () -> {
            int result = 10 / 0;
        });
    }
}
