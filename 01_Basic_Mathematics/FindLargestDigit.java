/*
 * ============================================================
 * Problem Name : Find Largest Digit
 * Category     : Basic Mathematics
 * Difficulty   : Easy
 * Language     : Java
 * ============================================================
 *
 * PROBLEM STATEMENT:
 *
 * Given a positive integer n, find the largest digit
 * present in the number.
 *
 * Example:
 * Input  : 13678
 * Output : 8
 *
 * Explanation:
 * The largest digit among 1, 3, 6, 7 and 8 is 8.
 *
 * ------------------------------------------------------------
 * INTUITION:
 *
 * Extract each digit from the number and compare it with
 * the largest digit found so far.
 *
 * Whenever a larger digit is encountered, update the
 * maximum variable.
 *
 * ------------------------------------------------------------
 * APPROACH:
 *
 * 1. Read the input number.
 * 2. Store the original number in a temporary variable.
 * 3. Initialize max to 0.
 * 4. Extract the last digit using temp % 10.
 * 5. Compare the extracted digit with max.
 * 6. If the digit is greater, update max.
 * 7. Remove the last digit using temp / 10.
 * 8. Repeat until temp becomes 0.
 * 9. Print max.
 *
 * ------------------------------------------------------------
 * EDGE CASES:
 *
 * Input  : 5555
 * Output : 5
 *
 * Input  : 1234
 * Output : 4
 *
 * Input  : 9081
 * Output : 9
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
 * - Maximum tracking
 * - Temporary variable
 *
 * ============================================================
 */

import java.util.*;

public class FindLargestDigit {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int digit = 0;
        int temp = n;
        int max = 0;

        while (temp != 0) {

            digit = temp % 10;

            if (digit > max) {
                max = digit;
            }

            temp = temp / 10;
        }

        System.out.println(max);
    }
}
