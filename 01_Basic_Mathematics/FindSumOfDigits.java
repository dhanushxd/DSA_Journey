/*
 * Problem Name: Find Sum of Digits
 * Category: Basic Mathematics
 * Difficulty: Easy
 * Language: Java
 *
 * Problem Statement:
 * Given an integer n, calculate and return the sum of its digits.
 *
 * Example:
 * Input: 12345
 * Output: 15
 *
 * Intuition:
 * Extract each digit from the number using the modulo operator (%)
 * and add it to a running sum.
 *
 * Approach:
 * 1. Store the original number in a temporary variable.
 * 2. Extract the last digit using temp % 10.
 * 3. Add the extracted digit to ans.
 * 4. Remove the last digit using temp / 10.
 * 5. Repeat until temp becomes 0.
 *
 * Edge Case:
 * Input: 0
 * Output: 0
 *
 * Time Complexity: O(d)
 * Space Complexity: O(1)
 *
 * d = Number of digits in the input.
 *
 * Key Concepts:
 * - while loop
 * - Modulo operator (%)
 * - Integer division (/)
 * - Running sum
 */

import java.util.*;

public class FindSumOfDigits {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int temp = n;
        int ans = 0;
        int digit = 0;

        if (n == 0) {
            System.out.print(0);
        } else {
            while (temp != 0) {
                digit = temp % 10;
                ans = ans + digit;
                temp = temp / 10;
            }

            System.out.print(ans);
        }

        sc.close();
    }
}
