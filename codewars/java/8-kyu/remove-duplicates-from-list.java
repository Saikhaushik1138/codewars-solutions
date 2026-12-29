import java.util.LinkedHashSet;

public class Solution {
    public static int[] distinct(int[] array) {
        LinkedHashSet<Integer> set = new LinkedHashSet<>();

        for (int i = 0; i < array.length; i++) {
            set.add(array[i]);
        }

        int[] result = new int[set.size()];
        int i = 0;

        for (int num : set) {
            result[i] = num;
            i++;
        }

        return result;
    }
}
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import java.util.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class SolutionTest {
    @Test @Order(0) @DisplayName("Empty array")
    void emptyArray() {
        test(new int[0], new int[0]);
    }

    @Test @Order(1) @DisplayName("Array of one element")
    void oneElement() {
        test(new int[]{1}, new int[]{1});
    }

    @Test @Order(2) @DisplayName("Array of distinct elements")
    void distinctElements() {
        test(new int[]{1,2}, new int[]{1,2});
    }
    
    @Test @Order(3) @DisplayName("Basic test case 1")
    void testBasicOne() {
        test(new int[]{1,2}, new int[]{1,1,2});
    }