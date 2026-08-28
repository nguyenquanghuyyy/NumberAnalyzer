import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class NumberAnalyzerTest {

    private final NumberAnalyzer analyzer = new NumberAnalyzer();

    // Statement Coverage tests

    @Test
    void shouldReturnPositive() {
        int[] numbers = {1, 2, 3};

        assertEquals("Positive", analyzer.analyze(numbers));
    }

    @Test
    void shouldReturnNegative() {
        int[] numbers = {-1, -2, -3};

        assertEquals("Negative", analyzer.analyze(numbers));
    }

    @Test
    void shouldReturnEqual() {
        int[] numbers = {1, -1, 0};

        assertEquals("Equal", analyzer.analyze(numbers));
    }

    // Path Coverage tests

    @Test
    void shouldHandleOnlyZero() {
        int[] numbers = {0};

        assertEquals("Equal", analyzer.analyze(numbers));
    }

    @Test
    void shouldHandlePositiveAndZero() {
        int[] numbers = {1, 0};

        assertEquals("Positive", analyzer.analyze(numbers));
    }

    @Test
    void shouldHandleNegativeAndZero() {
        int[] numbers = {-1, 0};

        assertEquals("Negative", analyzer.analyze(numbers));
    }

    @Test
    void shouldHandlePositiveAndNegative() {
        int[] numbers = {1, -1};

        assertEquals("Equal", analyzer.analyze(numbers));
    }

    @Test
    void shouldHandleMorePositiveThanNegative() {
        int[] numbers = {1, 2, -1};

        assertEquals("Positive", analyzer.analyze(numbers));
    }

    @Test
    void shouldHandleMoreNegativeThanPositive() {
        int[] numbers = {1, -1, -2};

        assertEquals("Negative", analyzer.analyze(numbers));
    }
}