/*
 * ============================================================
 * Problem Name : Count Digits
 * Category     : Basic Mathematics
 * Difficulty   : Easy
 * Language     : Java
 * ============================================================
 *
 * PROBLEM STATEMENT:
 *
 * Given a positive integer n, count the total number of
 * digits present in the number.
 *
 * Example:
 * Input  : 12345
 * Output : 5
 *
 * ------------------------------------------------------------
 * INTUITION:
 *
 * Every time we divide a number by 10, its last digit is
 * removed. By repeatedly performing this operation, we can
 * count how many digits the original number contains.
 *
 * ------------------------------------------------------------
 * APPROACH:
 *
 * 1. Read the input number.
 * 2. Store the original number in a temporary variable.
 * 3. Initialize a counter to 0.
 * 4. Repeatedly divide the temporary number by 10.
 * 5. Increment the counter after every division.
 * 6. Continue until the temporary number becomes 0.
 * 7. Return the counter.
 *
 * EDGE CASE:
 *
 * If the input is 0, the number contains exactly one digit.
 *
 * ------------------------------------------------------------
 * TIME COMPLEXITY:
 *
 * O(d), where d is the number of digits in the input.
 *
 * SPACE COMPLEXITY:
 *
 * O(1), as we use a fixed number of variables.
 *
 * ------------------------------------------------------------
 * KEY CONCEPTS:
 *
 * - While loop
 * - Integer division
 * - Counter variable
 * - Temporary variable
 *
 * ============================================================
 */

import java.util.*;

public class CountDigits {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int temp = n;
        int count = 0;

        if (n == 0) {
            count++;
        } else {
            while (temp != 0) {
                temp = temp / 10;
                count++;
            }
        }

        System.out.println(count);
    }
}
