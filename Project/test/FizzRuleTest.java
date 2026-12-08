import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class FizzRuleTest {
    @Test void testFizz() {
        assertTrue(FizzRule.isFizz(3));
        assertTrue(FizzRule.isFizz(9));
        assertTrue(FizzRule.isFizz(15));
    }

    @Test void testNotFizz() {
        assertFalse(FizzRule.isFizz(1));
        assertFalse(FizzRule.isFizz(5));
        assertFalse(FizzRule.isFizz(7));
    }
    
}
