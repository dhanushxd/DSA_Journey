/*
 * ============================================================
 * Problem Name : Count Odd Digits
 * Category     : Basic Mathematics
 * Difficulty   : Easy
 * Language     : Java
 * ============================================================
 *
 * PROBLEM STATEMENT:
 *
 * Given a positive integer n, count the number of odd digits
 * present in the given number.
 *
 * Example:
 * Input  : 13678
 * Output : 3
 *
 * Explanation:
 * The odd digits are 1, 3 and 7.
 *
 * ------------------------------------------------------------
 * INTUITION:
 *
 * Extract each digit from the number and check whether it
 * is odd or even. If the extracted digit is odd, increment
 * the counter.
 *
 * ------------------------------------------------------------
 * APPROACH:
 *
 * 1. Read the input number.
 * 2. Store it in a temporary variable.
 * 3. Initialize a counter to 0.
 * 4. Extract the last digit using temp % 10.
 * 5. Check whether the extracted digit is odd using % 2.
 * 6. If odd, increment the counter.
 * 7. Remove the last digit using temp / 10.
 * 8. Repeat until temp becomes 0.
 * 9. Print the counter.
 *
 * ------------------------------------------------------------
 * EDGE CASES:
 *
 * Input  : 2468
 * Output : 0
 *
 * Input  : 11111
 * Output : 5
 *
 * Input  : 0
 * Output : 0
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
 * - Modulo operator (%)
 * - Integer division (/)
 * - Conditional statements
 * - Counter variable
 *
 * ============================================================
 */

import java.util.*;

public class CountOddDigits {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int count = 0;
        int last = 0;
        int temp = n;

        while (temp != 0) {

            last = temp % 10;

            if (last % 2 != 0) {
                count++;
            }

            temp = temp / 10;
        }

        System.out.println(count);
    }
}
