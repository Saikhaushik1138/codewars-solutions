public class Solution {
    public static int[] solve(String[] arr) {
        int[] result = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            int count = 0;
            String word = arr[i].toLowerCase();

            for (int j = 0; j < word.length(); j++) {
                if (word.charAt(j) - 'a' == j) {
                    count++;
                }
            }

            result[i] = count;
        }

        return result;
    }
}
import org.junit.Test;
import static org.junit.Assert.assertArrayEquals;
import org.junit.runners.JUnit4;

public class SolutionTest{
    @Test
    public void sampleTest(){
        assertArrayEquals(new int[]{4,3,1},Solution.solve(new String[]{"abode","ABc","xyzD"}));
        assertArrayEquals(new int[]{4,3,0},Solution.solve(new String[]{"abide","ABc","xyz"}));
        assertArrayEquals(new int[]{6,5,7},Solution.solve(new String[]{"IAMDEFANDJKL","thedefgh","xyzDEFghijabc"}));
        assertArrayEquals(new int[]{1,3,1,3},Solution.solve(new String[]{"encode","abc","xyzD","ABmD"}));
    }
}
#include <criterion/criterion.h>