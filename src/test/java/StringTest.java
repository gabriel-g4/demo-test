import io.qameta.allure.Epic;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;


import static org.junit.jupiter.api.Assertions.assertEquals;

class StringTest {

    @Test
    @Tag("smoke")
    @DisplayName("Uppercase conversion works")
    void convertsToUpperCase() {
        assertEquals("ABC", "abc".toUpperCase());
    }
}