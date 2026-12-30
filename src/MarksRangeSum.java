
import java.util.Arrays;

public class MarksRangeSum {

    static int rangeSum(int[] prefix, int left, int right) {
        return prefix[right + 1] - prefix[left];
    }

    public static void main(String[] args) {

        int[] marks = {72, 85, 64, 91, 58, 77};

        int n = marks.length;

        int[] prefix = new int[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + marks[i];
        }

        System.out.println("Marks: " + Arrays.toString(marks));
        System.out.println("Prefix Sum: " + Arrays.toString(prefix));

        int[][] queries = {
            {0, 2},
            {3, 5}
        };

        System.out.println("\nRange Sum Results:");

        for (int i = 0; i < queries.length; i++) {

            int left = queries[i][0];
            int right = queries[i][1];

            int result = rangeSum(prefix, left, right);

            System.out.println("Query " + (i + 1) + ": " + result);
        }
    }
}
