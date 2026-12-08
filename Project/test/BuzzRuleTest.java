import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BuzzRuleTest {
    @Test void fiveIsBuzz()     { assertTrue(BuzzRule.isBuzz(5)); }
    @Test void tenIsBuzz()      { assertTrue(BuzzRule.isBuzz(10)); }
    @Test void fourIsNotBuzz()  { assertFalse(BuzzRule.isBuzz(4)); }
    @Test void oneIsNotBuzz()   { assertFalse(BuzzRule.isBuzz(1)); }
}
