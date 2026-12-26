/*
 * Problem Name: Add Digits
 * LeetCode ID: 258
 * Category: Basic Mathematics
 * Difficulty: Easy
 * Language: Java
 *
 * Problem Statement:
 * Given an integer num, repeatedly add all its digits until
 * the result has only one digit. Return that single digit.
 *
 * Example:
 * Input: num = 38
 * Output: 2
 *
 * Explanation:
 * 3 + 8 = 11
 * 1 + 1 = 2
 *
 * Intuition:
 * Extract each digit and calculate its sum.
 * Repeat the process until the number contains only one digit.
 *
 * Approach:
 * 1. Use an outer while loop to check whether num >= 10.
 * 2. Initialise sum = 0 for every outer-loop iteration.
 * 3. Use an inner while loop to extract individual digits.
 * 4. Extract the last digit using num % 10.
 * 5. Add the extracted digit to sum.
 * 6. Remove the last digit using num / 10.
 * 7. Assign the calculated sum back to num.
 * 8. Repeat until num becomes a single-digit number.
 *
 * Edge Cases:
 * Input: 0  -> Output: 0
 * Input: 9  -> Output: 9
 * Input: 10 -> Output: 1
 *
 * Time Complexity: O(log n)
 * Space Complexity: O(1)
 *
 * Key Concepts:
 * - Nested while loops
 * - Modulo operator (%)
 * - Integer division (/)
 * - Repeated digit extraction
 * - Running sum
 */

class Solution {
    public int addDigits(int num) {

        while (num >= 10) {
            int sum = 0;

            while (num > 0) {
                sum += num % 10;
                num /= 10;
            }

            num = sum;
        }

        return num;
    }
}
