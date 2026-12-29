public class Kata {
    public static int seatsInTheater(int nCols, int nRows, int col, int row) {
        int value = (nCols - col + 1) * (nRows - row);
        return value;
    }
}
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import org.junit.runners.JUnit4;

// TODO: Replace examples and use TDD development by writing your own tests

public class SolutionTest {
    @Test
    public void exampleTests() {
         assertEquals(96, Kata.seatsInTheater(16,11,5,3));
         assertEquals(0, Kata.seatsInTheater(1,1,1,1));
         assertEquals(18, Kata.seatsInTheater(13,6,8,3));
         assertEquals(99, Kata.seatsInTheater(60,100,60,1));
         assertEquals(0, Kata.seatsInTheater(1000,1000,1000,1000));
    }
}
Test(sample_test, basic_tests)