
import java.util.Arrays;
import java.util.Scanner;

public class MarksRangeSum {

    static long rangeSum(long[] prefix, int left, int right) {
        return prefix[right + 1] - prefix[left];
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid number of students!");
            return;
        }

        int[] marks = new int[n];
        long[] prefix = new long[n + 1];

        System.out.println("Enter marks of " + n + " students:");

        for (int i = 0; i < n; i++) {

            marks[i] = sc.nextInt();

            if (marks[i] < 0 || marks[i] > 100) {
                System.out.println("Invalid marks! Enter marks between 0 and 100.");
                return;
            }

            prefix[i + 1] = prefix[i] + marks[i];
        }

        System.out.println("Marks: " + Arrays.toString(marks));
        System.out.println("Prefix Sum: " + Arrays.toString(prefix));

        System.out.print("\nEnter number of queries: ");
        int q = sc.nextInt();

        if (q < 0) {
            System.out.println("Invalid number of queries!");
            return;
        }

        System.out.println("\nRange Sum Results:");

        for (int i = 0; i < q; i++) {

            System.out.println("\nQuery " + (i + 1));

            System.out.print("Enter left index: ");
            int left = sc.nextInt();

            System.out.print("Enter right index: ");
            int right = sc.nextInt();

            if (left < 0 || right >= n || left > right) {
                System.out.println("Invalid range! Enter 0 <= left <= right < " + n);
                continue;
            }

            long result = rangeSum(prefix, left, right);

            System.out.println("Range Sum: " + result);
        }

        sc.close();
    }
}
