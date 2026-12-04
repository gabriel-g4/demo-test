import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Tag;

class CalculatorTest {

    @Test
    @Tag("smoke")
    void addsTwoNumbers() {
        assertEquals(4, 2 + 2);
    }

    @Test
    @Tag("regression")
    void subtractsTwoNumbers() {
    	assertEquals(1, 3 - 2);
    }
}