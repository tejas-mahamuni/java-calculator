package in.smudge.calculator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class OperationTest {

    @Test
    void addition () {
        assertEquals(5.0, new Addition().doOps(3, 2), 0.0001);
    }

    @Test
    void addition1 () {
        assertEquals(7.21, new Addition().doOps(7.0, 0.21), 0.0001);
    }

    @Test
    void subtraction () {
        assertEquals(1.0, new Subtraction().doOps(3, 2), 0.0001);
    }

    @Test
    void multiply () {
        assertEquals(49, new Multiply().doOps(7, 7), 0.0001);
    }

    @Test
    void divide() {
        assertEquals(2.5, new Divide().doOps(5, 2), 0.0001);
    }
}
