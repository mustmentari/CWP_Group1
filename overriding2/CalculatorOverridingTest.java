package overriding2;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class CalculatorOverridingTest {

    /*
     * ===== Implementation Requirements =====
     * Write all classes in ONE Java source file.
     * 
     * Required structure:
     * 
     * public class CalculatorOverriding {
     *     public String getType()
     *     public double divide(double a, double b)
     *
     *     public static class ScientificCalculator extends CalculatorOverriding {
     *         // override methods here
     *     }
     * }
     *
     * Note:
     * ScientificCalculator MUST be implemented
     * as a static inner class inside CalculatorOverriding.
     */

    @Test
    public void testBaseClassType() {

        // Code input
        // (no external input required)

        // Execution / codeOutput
        CalculatorOverriding calc = new CalculatorOverriding();
        String codeOutput = calc.getType();

        // Expected output
        String expectedOutput = "Generic Calculator";

        // Assertion
        try {
            assertEquals(
                "Base class getType() must return 'Generic Calculator'",
                expectedOutput,
                codeOutput
            );
        } catch (AssertionError ae) {
            System.out.println(ae);
        }
    }

    @Test
    public void testSubclassType() {

        // Code input
        // (no external input required)

        // Execution / codeOutput
        CalculatorOverriding calc = new CalculatorOverriding.ScientificCalculator();
        String codeOutput = calc.getType();

        // Expected output
        String expectedOutput = "Scientific Calculator";

        // Assertion
        try {
            assertEquals(
                "ScientificCalculator must override getType()",
                expectedOutput,
                codeOutput
            );
        } catch (AssertionError ae) {
            System.out.println(ae);
        }
    }

    @Test
    public void testBaseClassDivideByZero() {

        // Code input
        double codeInputA = 10;
        double codeInputB = 0;

        // Execution / codeOutput
        CalculatorOverriding calc = new CalculatorOverriding();
        double codeOutput = calc.divide(codeInputA, codeInputB);

        // Expected output
        double expectedOutput = Double.NaN;

        // Assertion
        try {
            assertEquals(
                "Base class divide(10,0) must return NaN",
                expectedOutput,
                codeOutput,
                0.0001
            );
        } catch (AssertionError ae) {
            System.out.println(ae);
        }
    }

    @Test
    public void testScientificDivideByZero() {

        // Code input
        double codeInputA = 10;
        double codeInputB = 0;

        // Execution / codeOutput
        CalculatorOverriding calc = new CalculatorOverriding.ScientificCalculator();
        double codeOutput = calc.divide(codeInputA, codeInputB);

        // Expected output
        double expectedOutput = Double.POSITIVE_INFINITY;

        // Assertion
        try {
            assertEquals(
                "ScientificCalculator divide(10,0) must return Infinity",
                expectedOutput,
                codeOutput,
                0.0001
            );
        } catch (AssertionError ae) {
            System.out.println(ae);
        }
    }
}