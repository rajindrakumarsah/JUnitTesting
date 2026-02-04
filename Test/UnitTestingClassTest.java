import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UnitTestingClassTest {

    @Test
    @DisplayName("To test the add method")
    void add() {
        assertEquals(10, UnitTestingClass.add(5,5));
        assertEquals(13,UnitTestingClass.add(7,6));
    }

    @Test
    @DisplayName("To Test the add method")
    void multiply() {
        assertEquals(15,UnitTestingClass.multiply(5,3));
        assertEquals(15,UnitTestingClass.multiply(-5,-3));
    }

    @Test
    @DisplayName("To test the count method")
    void count() {
        assertEquals(3,UnitTestingClass.count("Raj","Ram","Rakesh"));
        assertEquals(2,UnitTestingClass.count("raj", ""));
    }
}