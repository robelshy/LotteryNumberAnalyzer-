public class LotteryNumberAnalyzer {
    public static void main(String[] args) {
        String[] winningNumbers = {"12-34-56-78-90", "33-44-11-66-22", "01-02-03-04-05"};

        String highestAverageNumber = "";
        double highestAverage = 0.0;

        for (String number : winningNumbers) {
            System.out.println("Analyzing: " + number);

            String cleanedNumber = number.replace("-", "");

            char[] digitChars = cleanedNumber.toCharArray();
            int[] digits = new int[digitChars.length];

            for (int i = 0; i < digitChars.length; i++) {
                digits[i] = Character.getNumericValue(digitChars[i]);
            }

            int sum = 0;
            for (int digit : digits) {
                sum += digit;
            }

            double average = (double) sum / digits.length;

            System.out.println("Digit Sum: " + sum + ", Digit Average: " + average);
            System.out.println();

            if (average > highestAverage) {
                highestAverage = average;
                highestAverageNumber = number;
            }
        }

        System.out.println("The winning number with the highest average is: " +
                highestAverageNumber + " with an average of " + highestAverage);
    }
}
