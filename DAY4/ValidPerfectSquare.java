/*
====================================================
LeetCode 367: Valid Perfect Square
====================================================

Difficulty: Easy
Pattern   : Binary Search / Math
Language  : Java

----------------------------------------------------
PROBLEM STATEMENT:
----------------------------------------------------
Given a positive integer num, return true if num is a
perfect square, otherwise return false.

A perfect square is an integer that is the square of
an integer (e.g., 1, 4, 9, 16, 25, ...).

• Do NOT use built-in sqrt functions
• num is a positive integer

----------------------------------------------------
EXAMPLES:
----------------------------------------------------
Input: 16
Output: true

Input: 14
Output: false

----------------------------------------------------
WHY THIS PROBLEM IS TRICKY:
----------------------------------------------------
• Cannot directly use Math.sqrt()
• Squaring large numbers may cause overflow
• Need an efficient approach better than linear scan

----------------------------------------------------
KEY INSIGHT / PATTERN:
----------------------------------------------------
Binary Search on Answer

• If x² == num → perfect square
• If x² < num  → search right half
• If x² > num  → search left half

Use long type to prevent overflow when squaring.

----------------------------------------------------
STEP-BY-STEP APPROACH:
----------------------------------------------------
1. If num < 1 → return false
2. Initialize left = 1, right = num
3. Perform binary search:
    - mid = (left + right) / 2
   - sq = mid * mid
4. Compare sq with num
5. If equal → return true
6. If not found → return false

----------------------------------------------------
TIME & SPACE COMPLEXITY:
----------------------------------------------------
Time Complexity  : O(log n)
Space Complexity : O(1)

----------------------------------------------------
COMMON MISTAKES:
----------------------------------------------------
✘ Using Math.sqrt()
✘ Integer overflow when squaring mid
✘ Using linear scan (O(n))

----------------------------------------------------
WHAT YOU SHOULD LEARN:
----------------------------------------------------
✔ Binary search can be applied on values, not just arrays
✔ Always think about overflow in arithmetic operations
✔ O(log n) solutions are preferred for large inputs

====================================================
CODE IMPLEMENTATION + TEST CASES
====================================================
*/

public class ValidPerfectSquare {

    // LeetCode-compatible method
    public static boolean isPerfectSquare(int num) {

        if (num < 1) return false;

        long left = 1;
        long right = num;

        while (left <= right) {

            long mid = left + (right - left) / 2;
            long sq = mid * mid;

            if (sq == num) {
                return true;
            } else if (sq < num) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return false;
    }

    // Main method with test cases
    public static void main(String[] args) {

        System.out.println("Test Case 1:");
        int num1 = 16;
        System.out.println("Input: " + num1);
        System.out.println("Output: " + isPerfectSquare(num1)); // Expected: true

        System.out.println("\nTest Case 2:");
        int num2 = 14;
        System.out.println("Input: " + num2);
        System.out.println("Output: " + isPerfectSquare(num2)); // Expected: false

        System.out.println("\nTest Case 3:");
        int num3 = 1;
        System.out.println("Input: " + num3);
        System.out.println("Output: " + isPerfectSquare(num3)); // Expected: true

        System.out.println("\nTest Case 4:");
        int num4 = 808201;
        System.out.println("Input: " + num4);
        System.out.println("Output: " + isPerfectSquare(num4)); // Expected: true (899²)

        System.out.println("\nTest Case 5:");
        int num5 = 2147395600;
        System.out.println("Input: " + num5);
        System.out.println("Output: " + isPerfectSquare(num5)); // Expected: true (46340²)
    }
}
