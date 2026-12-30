
import java.util.Arrays;

public class MarksRangeSumBenchmark {

    static volatile long resultHolder;

    static long bruteForce(int[] marks, int left, int right) {
        long sum = 0;

        for (int i = left; i <= right; i++) {
            sum += marks[i];
        }

        return sum;
    }

    static long[] buildPrefix(int[] marks) {
        long[] prefix = new long[marks.length + 1];

        for (int i = 0; i < marks.length; i++) {
            prefix[i + 1] = prefix[i] + marks[i];
        }

        return prefix;
    }

    static long prefixSum(long[] prefix, int left, int right) {
        return prefix[right + 1] - prefix[left];
    }

    static long runBrute(int[] marks, int[] left, int[] right) {
        long total = 0;

        for (int i = 0; i < left.length; i++) {
            total += bruteForce(marks, left[i], right[i]);
        }

        return total;
    }

    static long runPrefix(long[] prefix, int[] left, int[] right) {
        long total = 0;

        for (int i = 0; i < left.length; i++) {
            total += prefixSum(prefix, left[i], right[i]);
        }

        return total;
    }

    static double median(long[] values) {
        Arrays.sort(values);

        return values[values.length / 2] / 1_000_000.0;
    }

    static void benchmark(int n, int q) {

        int[] marks = new int[n];

        for (int i = 0; i < n; i++) {
            marks[i] = (i * 37 + 53) % 101;
        }

        int[] left = new int[q];
        int[] right = new int[q];

        for (int i = 0; i < q; i++) {
            left[i] = (i * 17) % n;
            right[i] = left[i] + (n - 1 - left[i]) / 2;
        }

        // JVM warm-up
        for (int i = 0; i < 5; i++) {

            resultHolder = runBrute(marks, left, right);

            long[] prefix = buildPrefix(marks);

            resultHolder = runPrefix(prefix, left, right);
        }

        long[] bruteTimes = new long[9];
        long[] buildTimes = new long[9];
        long[] queryTimes = new long[9];
        long[] totalTimes = new long[9];

        long bruteResult = 0;
        long prefixResult = 0;

        for (int i = 0; i < 9; i++) {

            long start = System.nanoTime();

            bruteResult = runBrute(marks, left, right);

            bruteTimes[i] = System.nanoTime() - start;

            start = System.nanoTime();

            long[] prefix = buildPrefix(marks);

            buildTimes[i] = System.nanoTime() - start;

            start = System.nanoTime();

            prefixResult = runPrefix(prefix, left, right);

            queryTimes[i] = System.nanoTime() - start;

            totalTimes[i] = buildTimes[i] + queryTimes[i];

            resultHolder = bruteResult + prefixResult;
        }

        System.out.println("\nDataset Size: " + n);
        System.out.println("Number of Queries: " + q);

        if (bruteResult != prefixResult) {
            System.out.println("Results Verified: NO");
            return;
        }

        System.out.printf("Brute Force Median: %.6f ms%n", median(bruteTimes));
        System.out.printf("Prefix Build Median: %.6f ms%n", median(buildTimes));
        System.out.printf("Prefix Query Median: %.6f ms%n", median(queryTimes));
        System.out.printf("Prefix Total Median: %.6f ms%n", median(totalTimes));

        System.out.println("Results Verified: YES");
    }

    public static void main(String[] args) {

        System.out.println("EXAMDESK - PERFORMANCE COMPARISON");
        System.out.println("----------------------------------");
        System.out.println("Warm-up Runs: 5");
        System.out.println("Measured Runs: 9");
        System.out.println("Measurement: Median");

        int queries = 10000;

        benchmark(10000, queries);
        benchmark(25000, queries);
        benchmark(50000, queries);
    }
}
