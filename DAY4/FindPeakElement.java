/*
====================================================
LeetCode 162: Find Peak Element
====================================================

Difficulty: Medium
Pattern   : Array / Peak Finding
Language  : Java

----------------------------------------------------
PROBLEM STATEMENT:
----------------------------------------------------
A peak element is an element that is strictly greater
than its neighbors.

Given an integer array nums, find a peak element and
return its index.

• nums[i] != nums[i + 1] for all valid i
• You may imagine nums[-1] = nums[n] = -∞
• If multiple peaks exist, return any one

----------------------------------------------------
EXAMPLES:
----------------------------------------------------
Input:  [1,2,3,1]
Output: 2
Explanation: 3 is greater than its neighbors.

Input:  [1,2,1,3,5,6,4]
Output: 1 or 5

----------------------------------------------------
WHY THIS PROBLEM IS TRICKY:
----------------------------------------------------
• A peak is NOT necessarily the maximum element
• Peaks can exist at boundaries
• Multiple valid answers are possible

----------------------------------------------------
KEY INSIGHT / THINKING PROCESS:
----------------------------------------------------
1. Single element array → always a peak
2. First element is a peak if it is greater than second
3. Last element is a peak if it is greater than second last
4. Otherwise, check middle elements:
   nums[i] > nums[i-1] AND nums[i] > nums[i+1]

----------------------------------------------------
STEP-BY-STEP APPROACH (LINEAR SCAN):
----------------------------------------------------
1. If array length is 1 → return index 0
2. Check first element
3. Check last element
4. Traverse from index 1 to n-2
5. Return index where peak condition is satisfied

----------------------------------------------------
TIME & SPACE COMPLEXITY:
----------------------------------------------------
Time Complexity  : O(n)
Space Complexity : O(1)

----------------------------------------------------
COMMON MISTAKES:
----------------------------------------------------
✘ Forgetting boundary elements can be peaks
✘ Comparing with only one neighbor
✘ Assuming peak must be global maximum

----------------------------------------------------
WHAT YOU SHOULD LEARN:
----------------------------------------------------
✔ Always handle edge cases first
✔ Local conditions can solve global-looking problems
✔ Multiple correct answers can exist in problems

====================================================
CODE IMPLEMENTATION + TEST CASES
====================================================
*/

class FindPeakElement {

    // LeetCode-compatible method
    public static int findPeakElement(int[] nums) {

        int n = nums.length;

        // Case 1: Single element
        if (n == 1) return 0;

        // Case 2: First element is a peak
        if (nums[0] > nums[1]) return 0;

        // Case 3: Last element is a peak
        if (nums[n - 1] > nums[n - 2]) return n - 1;

        // Case 4: Check middle elements
        for (int i = 1; i < n - 1; i++) {
            if (nums[i] > nums[i - 1] && nums[i] > nums[i + 1]) {
                return i;
            }
        }

        // Should never reach here due to problem constraints
        return -1;
    }

    // Utility method to print array
    private static void printArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) System.out.print(", ");
        }
        System.out.println("]");
    }

    // Main method with test cases
    public static void main(String[] args) {

        System.out.println("Test Case 1:");
        int[] nums1 = {1, 2, 3, 1};
        printArray(nums1);
        System.out.println("Peak Index: " + findPeakElement(nums1));
        // Expected: 2

        System.out.println("\nTest Case 2:");
        int[] nums2 = {1, 2, 1, 3, 5, 6, 4};
        printArray(nums2);
        System.out.println("Peak Index: " + findPeakElement(nums2));
        // Expected: 1 or 5

        System.out.println("\nTest Case 3:");
        int[] nums3 = {1};
        printArray(nums3);
        System.out.println("Peak Index: " + findPeakElement(nums3));
        // Expected: 0

        System.out.println("\nTest Case 4:");
        int[] nums4 = {5, 4, 3, 2, 1};
        printArray(nums4);
        System.out.println("Peak Index: " + findPeakElement(nums4));
        // Expected: 0

        System.out.println("\nTest Case 5:");
        int[] nums5 = {1, 2, 3, 4, 5};
        printArray(nums5);
        System.out.println("Peak Index: " + findPeakElement(nums5));
        // Expected: 4
    }
}
