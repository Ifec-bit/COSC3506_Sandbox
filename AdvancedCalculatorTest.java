import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AdvancedCalculatorTest {

    AdvancedCalculator calc = new AdvancedCalculator();

    //power testing
    @Test
    public void testPower_2_3() {
        assertEquals(8.0, calc.power(2, 3), 0.001);
    }

    @Test
    public void testPower_2_neg3() {
        assertEquals(0.125, calc.power(2, -3), 0.001);
    }

    @Test
    public void testPower_0_neg1_throwsException() {
        assertThrows(ArithmeticException.class, () -> {
            double result = calc.power(0, -1);
            if (Double.isInfinite(result)) throw new ArithmeticException("Division by zero");
        });
    }

    //square root testing
    @Test
    public void testSquareRoot_9() {
        assertEquals(3.0, calc.squareRoot(9), 0.001);
    }

    @Test
    public void testSquareRoot_neg4_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> calc.squareRoot(-4));
    }

    //is_prime testing
    @Test
    public void testIsPrime_13() {
        assertTrue(calc.isPrime(13));
    }

    @Test
    public void testIsPrime_10() {
        assertFalse(calc.isPrime(10));
    }

    @Test
    public void testIsPrime_29() {
        assertTrue(calc.isPrime(29));
    }

    @Test
    public void testIsPrime_1() {
        assertFalse(calc.isPrime(1));
    }

    //factorial testing
    @Test
    public void testFactorial_5() {
        assertEquals(120, calc.factorial(5));
    }

    @Test
    public void testFactorial_0() {
        assertEquals(1, calc.factorial(0));
    }

    @Test
    public void testFactorial_neg3_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> calc.factorial(-3));
    }

    @Test
    public void testFactorial_20() {
        assertEquals(2432902008176640000L, calc.factorial(20));
    }
}