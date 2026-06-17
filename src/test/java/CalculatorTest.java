import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest{

    @Test
    void testAdd(){
        Calculator c = new Calculator();
        assertEquals(15, c.add(10, 5));
    }
}