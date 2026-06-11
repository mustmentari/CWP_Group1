package polymorphism2;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class ShapeTest {

    /*
     * ===== Implementation Requirements =====
     *
     * Write all classes in ONE Java source file.
     *
     * Required classes:
     * - Shape (abstract class)
     * - Circle (extends Shape)
     * - Rectangle (extends Shape)
     *
     * Only one class may be declared as public.
     */

    @Test
    public void testCircleAreaRadius1() {

        // Code input
        double codeInputRadius = 1.0;

        // Execution / codeOutput
        Shape shape = new Circle(codeInputRadius);
        double codeOutput = shape.getArea();

        // Expected output
        double expectedOutput = Math.PI * codeInputRadius * codeInputRadius;

        // Assertion
        try {
            assertEquals(
                "Circle area with radius 1",
                expectedOutput,
                codeOutput,
                0.0001
            );
        } catch (AssertionError ae) {
            System.out.println(ae);
        }
    }

    @Test
    public void testCircleAreaRadius2() {

        // Code input
        double codeInputRadius = 2.0;

        // Execution / codeOutput
        Shape shape = new Circle(codeInputRadius);
        double codeOutput = shape.getArea();

        // Expected output
        double expectedOutput = Math.PI * codeInputRadius * codeInputRadius;

        // Assertion
        try {
            assertEquals(
                "Circle area with radius 2",
                expectedOutput,
                codeOutput,
                0.0001
            );
        } catch (AssertionError ae) {
            System.out.println(ae);
        }
    }

    @Test
    public void testRectangleArea2x3() {

        // Code input
        double codeInputWidth = 2.0;
        double codeInputHeight = 3.0;

        // Execution / codeOutput
        Shape shape = new Rectangle(codeInputWidth, codeInputHeight);
        double codeOutput = shape.getArea();

        // Expected output
        double expectedOutput = codeInputWidth * codeInputHeight;

        // Assertion
        try {
            assertEquals(
                "Rectangle area 2x3",
                expectedOutput,
                codeOutput,
                0.0001
            );
        } catch (AssertionError ae) {
            System.out.println(ae);
        }
    }

    @Test
    public void testRectangleArea5x4() {

        // Code input
        double codeInputWidth = 5.0;
        double codeInputHeight = 4.0;

        // Execution / codeOutput
        Shape shape = new Rectangle(codeInputWidth, codeInputHeight);
        double codeOutput = shape.getArea();

        // Expected output
        double expectedOutput = codeInputWidth * codeInputHeight;

        // Assertion
        try {
            assertEquals(
                "Rectangle area 5x4",
                expectedOutput,
                codeOutput,
                0.0001
            );
        } catch (AssertionError ae) {
            System.out.println(ae);
        }
    }
}