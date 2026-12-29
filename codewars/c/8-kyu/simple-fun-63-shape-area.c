int shapeArea(int n) {
    int s = 0;

    for (int i = 1; i <= n - 1; i++) {
        s += (n - i);
    }

    int p = 4 * s;
    return p + 1;
}
#include <criterion/criterion.h>

int shapeArea(int n);

void test(int test_n, int expected) {
    int submitted = shapeArea(test_n);
    cr_assert_eq(expected, submitted, "Expected: %i  Submitted: %i\n", expected, submitted);
}

Test(Fixed_Tests, should_pass_all_the_tests_provided) {
    test(2, 5);
    test(3, 13);
    test(1, 1);
    test(5, 41);
}