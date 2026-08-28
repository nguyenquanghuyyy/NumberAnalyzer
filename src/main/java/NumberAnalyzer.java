public class NumberAnalyzer {

    public String analyze(int[] numbers) {
        int positive = 0;
        int negative = 0;
        int zero = 0;

        for (int number : numbers) {
            if (number > 0) {
                positive++;
            } else if (number < 0) {
                negative++;
            } else {
                zero++;
            }
        }

        if (positive > negative) {
            return "Positive";
        } else if (negative > positive) {
            return "Negative";
        } else {
            return "Equal";
        }
    }
}