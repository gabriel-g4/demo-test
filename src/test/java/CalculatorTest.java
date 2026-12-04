import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Tag;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.DisplayName;

class CalculatorTest {

    @Test
    @Tag("smoke")
    @DisplayName("Adding two numbers returns their sum")
    @Description("Checks that 2 + 2 gives 4")
    @Severity(SeverityLevel.CRITICAL)
    void addsTwoNumbers() {
        assertEquals(4, 2 + 2);
    }

    @Test
    @Tag("regression")
    @DisplayName("Subtracting two numbers returns the difference")
    @Severity(SeverityLevel.NORMAL)
    void subtractsTwoNumbers() {
        assertEquals(1, 3 - 2);
    }
}