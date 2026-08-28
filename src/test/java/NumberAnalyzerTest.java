import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class NumberAnalyzerTest {

    private final NumberAnalyzer analyzer = new NumberAnalyzer();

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
}