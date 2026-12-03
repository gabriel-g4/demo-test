import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculatorTest {

    @Test
    void addsTwoNumbers() {
        assertEquals(4, 2 + 2);
    }

    @Test
    void subtractsTwoNumbers() {
    	assertEquals(1, 3 - 2);
    }
}