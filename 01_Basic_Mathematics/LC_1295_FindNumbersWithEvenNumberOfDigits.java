/*
 * ============================================================
 * Problem Name : Count the Digits That Divide a Number
 * LeetCode ID  : 2520
 * Category     : Basic Mathematics
 * Difficulty   : Easy
 * Language     : Java
 *
 * Problem Link:
 * https://leetcode.com/problems/count-the-digits-that-divide-a-number/
 * ============================================================
 *
 * PROBLEM STATEMENT:
 *
 * Given an integer num, return the number of digits in num
 * that divide num evenly.
 *
 * A digit cannot be zero because division by zero is undefined.
 *
 * Example:
 * Input  : 1248
 * Output : 4
 *
 * Explanation:
 * 1248 is divisible by 1, 2, 4 and 8.
 *
 * ------------------------------------------------------------
 * INTUITION:
 *
 * Extract each digit from the original number and check
 * whether the original number is divisible by that digit.
 *
 * If the digit is non-zero and divides the original number
 * evenly, increment the counter.
 *
 * ------------------------------------------------------------
 * APPROACH:
 *
 * 1. Store the original number in a temporary variable.
 * 2. Initialize a counter to 0.
 * 3. Extract the last digit using temp % 10.
 * 4. Check whether the digit is non-zero.
 * 5. Check whether num % last == 0.
 * 6. If both conditions are satisfied, increment the counter.
 * 7. Remove the last digit using temp / 10.
 * 8. Repeat until temp becomes 0.
 * 9. Return the counter.
 *
 * ------------------------------------------------------------
 * EDGE CASES:
 *
 * Input  : 7
 * Output : 1
 *
 * Input  : 1012
 * Output : 3
 *
 * Zero digits are skipped to avoid division by zero.
 *
 * ------------------------------------------------------------
 * TIME COMPLEXITY:
 *
 * O(d), where d is the number of digits in num.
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
 * - Divisibility
 * - Conditional statements
 * - Counter variable
 *
 * ============================================================
 */

class Solution {
    public int countDigits(int num) {

        int temp = num;
        int ans = 0;
        int last = 0;

        while(temp != 0) {

            last = temp % 10;

            if(last != 0 && num % last == 0) {
                ans++;
            }

            temp = temp / 10;
        }

        return ans;
    }
}
