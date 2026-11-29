import java.util.Scanner;
import java.util.Arrays;

public class GraceMarks {

    static int minUnits(int n, int[] units, int[] memo, int[] choice) {

        if (n == 0) {
            return 0;
        }

        if (memo[n] != -2) {
            return memo[n];
        }

        int min = Integer.MAX_VALUE;

        for (int unit : units) {

            if (n >= unit) {

                int subResult = minUnits(n - unit, units, memo, choice);

                if (subResult != -1 && subResult + 1 < min) {
                    min = subResult + 1;
                    choice[n] = unit;
                }
            }
        }

        if (min == Integer.MAX_VALUE) {
            memo[n] = -1;
        } else {
            memo[n] = min;
        }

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
            int[] choice = new int[target + 1];

            Arrays.fill(memo, -2);

            int answer = minUnits(target, units, memo, choice);

            if (answer == -1) {
                System.out.println("Target cannot be achieved with these denominations.");
            } else {
                System.out.println("Minimum units required: " + answer);

                if (target == 0) {
                    System.out.println("No units required.");
                } else {
                    System.out.print("Selected combination: ");

                    int remaining = target;

                    while (remaining > 0) {
                        int selected = choice[remaining];

                        System.out.print(selected);

                        remaining -= selected;

                        if (remaining > 0) {
                            System.out.print(" + ");
                        }
                    }

                    System.out.println();
                }
            }
        }

        sc.close();
    }


}

