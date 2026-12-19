/*
 * ============================================================
 * Problem Name : Find Numbers with Even Number of Digits
 * LeetCode ID  : 1295
 * Category     : Basic Mathematics
 * Difficulty   : Easy
 * Language     : Java
 *
 * Problem Link:
 * https://leetcode.com/problems/find-numbers-with-even-number-of-digits/
 * ============================================================
 *
 * PROBLEM STATEMENT:
 *
 * Given an array of integers nums, return how many of them
 * contain an even number of digits.
 *
 * Example:
 * Input  : [12, 345, 2, 6, 7896]
 * Output : 2
 *
 * Explanation:
 * 12 contains 2 digits.
 * 345 contains 3 digits.
 * 2 contains 1 digit.
 * 6 contains 1 digit.
 * 7896 contains 4 digits.
 *
 * Therefore, 12 and 7896 have an even number of digits.
 *
 * ------------------------------------------------------------
 * INTUITION:
 *
 * Traverse every element in the array and count the number
 * of digits it contains.
 *
 * If the digit count is even, increment the result counter.
 *
 * ------------------------------------------------------------
 * APPROACH:
 *
 * 1. Initialize a counter to 0.
 * 2. Traverse the array using a for loop.
 * 3. Store the current array element in a temporary variable.
 * 4. Initialize a digit counter to 0.
 * 5. Repeatedly divide the temporary number by 10.
 * 6. Increment the digit counter after each division.
 * 7. Check whether the digit count is even using % 2.
 * 8. If even, increment the result counter.
 * 9. Return the result counter.
 *
 * ------------------------------------------------------------
 * EXAMPLE:
 *
 * Input  : [12, 345, 2, 6, 7896]
 * Output : 2
 *
 * ------------------------------------------------------------
 * TIME COMPLEXITY:
 *
 * O(n * d), where:
 * n = Number of elements in the array.
 * d = Maximum number of digits in an element.
 *
 * SPACE COMPLEXITY:
 *
 * O(1), as we use a fixed number of variables.
 *
 * ------------------------------------------------------------
 * KEY CONCEPTS:
 *
 * - Arrays
 * - For loop
 * - While loop
 * - Integer division (/)
 * - Modulo operator (%)
 * - Counter variables
 * - Temporary variables
 *
 * ============================================================
 */

class Solution {
    public int findNumbers(int[] nums) {

        int count = 0;

        for(int i = 0; i < nums.length; i++) {

            int temp = nums[i];
            int digcount = 0;

            while(temp > 0) {
                digcount++;
                temp = temp / 10;
            }

            if(digcount % 2 == 0) {
                count++;
            }
        }

        return count;
    }
}
