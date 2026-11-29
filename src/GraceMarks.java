import java.util.Scanner;
import java.util.Arrays;

public class GraceMarks {
    static int minUnits(int n, int[] units, int[] memo) {

        if (n == 0) {
            return 0;
        }

        if (memo[n] != -1) {
            return memo[n];
        }

        int min = Integer.MAX_VALUE;

        for (int unit : units) {
            if (n >= unit) {
                int result = 1 + minUnits(n - unit, units, memo);
                min = Math.min(min, result);
            }
        }

        memo[n] = min;

        return memo[n];
    }


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("No. of denominations: ");
        int count = sc.nextInt();

        if (count <= 0) {
            System.out.println("Number of denominations must be positive.");
            sc.close();
            return;
        }

        int[] units = new int[count];

        System.out.println("Enter denominations:");

        for (int i = 0; i < count; i++) {
            units[i] = sc.nextInt();

            if (units[i] <= 0) {
                System.out.println("Denominations must be positive.");
                sc.close();
                return;
            }

            for (int j = 0; j < i; j++) {
                if (units[i] == units[j]) {
                    System.out.println("Duplicate denominations are not allowed.");
                    sc.close();
                    return;
                }
            }
        }

        System.out.print("Enter target grace marks: ");
        int target = sc.nextInt();

        if (target < 0) {
            System.out.println("Target cannot be negative.");
        } else {

            int[] memo = new int[target + 1];

            Arrays.fill(memo, -1);

            int answer = minUnits(target, units, memo);

            System.out.println("Minimum units required: " + answer);
        }

        sc.close();
    }


}

