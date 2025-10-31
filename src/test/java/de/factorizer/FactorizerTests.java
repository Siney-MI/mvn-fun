package de.factorizer;

import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.hamcrest.MatcherAssert.assertThat;


public class FactorizerTests {

    //Unit-under-test
    Factorizer factorizer = Factorizer.getInstance();

    /**
     * Test regular cases: n=1, n=2, n=3, n=4, n=27, n=65536, n=10952347,
     * n=100000039 (prime number).
     */
    @Test
    @Order(100)
    void test100_factorize_regular_cases() {

        //1 Option 
        int n = 1;
        List<Integer> actual = factorizer.factorize(n);
        List<Integer> expected = List.of(1);
        assertThat(expected, is(actual));
        //
        n = 2;
        actual = factorizer.factorize(n);
        expected = List.of(2);
        assertThat(expected, is(actual));
        //
         n = 3;
        actual = factorizer.factorize(n);
        expected = List.of(3);
        assertThat(expected, is(actual));
        //
         n = 4;
        actual = factorizer.factorize(n);
        expected = List.of(2, 2);
        assertThat(expected, is(actual));
        //
         n = 27;
        actual = factorizer.factorize(n);
        expected = List.of(3,3, 3);
        assertThat(expected, is(actual));
        //
        n = 65536;
        actual = factorizer.factorize(n);
        expected = List.of(2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2);
        assertThat(expected, is(actual));

        n = 10952347;
        actual = factorizer.factorize(n);
        expected = List.of(7, 23, 59, 1153);
        assertThat(expected, is(actual));

        n = 100000039;
        actual = factorizer.factorize(n);
        expected = List.of(100000039);
        assertThat(expected, is(actual));
    }

    /**
     * Test valid corner cases: n=0, n=2147483646 (MAX_INT-1), n=2147483647 (MAX_INT).
     */
    @Test
    @Order(200)
    void test200_factorize_corner_cases() {
    Stream.of(
            new Object[]{0, List.of(0)},
            new Object[]{2147483646, List.of(2, 3, 3, 7, 11, 31, 151, 331)},
            new Object[]{2147483647, List.of(2147483647)} // prime number
    ).forEach(data -> {
        int n = (Integer) data[0];
        List<Integer> expected = (List<Integer>) data[1];
        List<Integer> actual = factorizer.factorize(n);
        assertThat(actual, is(expected));
    });
}

    /**
     * Test (invalid) exception cases: n=-1, n=-10, n=-2147483648.
     * Exception cases that test that method {@code factorize(int n)} throws
     * {@code IllegalArgumentException} with message: "illegal negative parameter: n".
     */
    @Test
    @Order(300)
       void test300_factorize_exception_cases() {

        Stream.of(-1, -10, Integer.MIN_VALUE)
                .forEach(n -> {
                    IllegalArgumentException ex = assertThrows(
                            IllegalArgumentException.class,
                            () -> factorizer.factorize(n)
                    );
                    assertThat(ex.getMessage(), is(String.format("illegal negative parameter : %d", n)));
                });
}
}
