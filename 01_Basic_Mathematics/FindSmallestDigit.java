/*
 * ============================================================
 * Problem Name : Find Smallest Digit
 * Category     : Basic Mathematics
 * Difficulty   : Easy
 * Language     : Java
 * ============================================================
 *
 * PROBLEM STATEMENT:
 *
 * Given a positive integer n, find the smallest digit
 * present in the number.
 *
 * Example:
 * Input  : 57346
 * Output : 3
 *
 * ------------------------------------------------------------
 * INTUITION:
 *
 * Extract each digit from the number and compare it with
 * the smallest digit found so far.
 *
 * Whenever a smaller digit is encountered, update the
 * minimum variable.
 *
 * ------------------------------------------------------------
 * APPROACH:
 *
 * 1. Read the input number.
 * 2. Store it in a temporary variable.
 * 3. Extract the first digit and initialise min with it.
 * 4. Remove the extracted digit from temp.
 * 5. Extract the remaining digits one by one.
 * 6. Compare each digit with the current minimum.
 * 7. If a smaller digit is found, update min.
 * 8. Repeat until temp becomes 0.
 * 9. Print min.
 *
 * ------------------------------------------------------------
 * EDGE CASES:
 *
 * Input  : 5555
 * Output : 5
 *
 * Input  : 90080
 * Output : 0
 *
 * Input  : 1234
 * Output : 1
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
 * - Running minimum
 * - Temporary variable
 *
 * ============================================================
 */

import java.util.*;

class Main {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int temp = n;
        int min = 0;
        int digit;

        if(temp == 0) {
            System.out.print("0");
        }
        else {
            digit = temp % 10;
            min = digit;
            temp = temp / 10;

            while(temp != 0) {
                digit = temp % 10;

                if(digit < min) {
                    min = digit;
                }

                temp = temp / 10;
            }
        }

        System.out.print(min);
    }
}
