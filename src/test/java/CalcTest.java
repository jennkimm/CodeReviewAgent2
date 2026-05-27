import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CalcTest {

    @Test
    void positiveTest() {

        ArrayList<Integer> input =
                new ArrayList<>(Arrays.asList(1, 5, 10));

        ArrayList<Integer> expected =
                new ArrayList<>(Arrays.asList(1, 5, 10));

        assertEquals(expected, Calc.getAbsolute(input));
    }

    @Test
    void negativeTest() {

        ArrayList<Integer> input =
                new ArrayList<>(Arrays.asList(-1, -5, -10));

        ArrayList<Integer> expected =
                new ArrayList<>(Arrays.asList(1, 5, 10));

        assertEquals(expected, Calc.getAbsolute(input));
    }

    @Test
    void zeroTest() {

        ArrayList<Integer> input =
                new ArrayList<>(Arrays.asList(0, 0, 0));

        ArrayList<Integer> expected =
                new ArrayList<>(Arrays.asList(0, 0, 0));

        assertEquals(expected, Calc.getAbsolute(input));
    }

    @Test
    void mixTest() {

        ArrayList<Integer> input =
                new ArrayList<>(Arrays.asList(-3, 0, 7, -15));

        ArrayList<Integer> expected =
                new ArrayList<>(Arrays.asList(3, 0, 7, 15));

        assertEquals(expected, Calc.getAbsolute(input));
    }
}
