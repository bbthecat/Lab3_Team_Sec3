import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class FizzBuzzTest {
    // Fizz (Nattacha_5826)
    @Test void multipleOf3ReturnsFizz() {
        assertEquals("Fizz", FizzBuzz.convert(3));
        assertEquals("Fizz", FizzBuzz.convert(9));
        assertEquals("Fizz", FizzBuzz.convert(99));
    }
    @Test void otherNumbersReturnNumber() {
        assertEquals("1", FizzBuzz.convert(1));
        assertEquals("98", FizzBuzz.convert(98));
    }
    @Test void generatesOneToHundred() {
        var list = FizzBuzz.generate();
        assertEquals(100, list.size());
        assertEquals("1", list.get(0));
        assertEquals("Fizz", list.get(2));
    }
}
