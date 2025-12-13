/*
====================================================
LeetCode 349: Intersection of Two Arrays
====================================================

Difficulty: Easy
Pattern   : Hashing / Set
Language  : Java

----------------------------------------------------
PROBLEM STATEMENT:
----------------------------------------------------
Given two integer arrays arr1 and arr2, return an array
of their intersection.

• Each element in the result must be UNIQUE
• Order of elements does NOT matter

----------------------------------------------------
EXAMPLES:
----------------------------------------------------
Input:
arr1 = [1,2,2,1]
arr2 = [2,2]

Output:
[2]

----------------------------------------------------
WHY THIS PROBLEM IS TRICKY:
----------------------------------------------------
• Both arrays may contain duplicates
• Result must contain only unique elements
• Brute force comparison leads to O(n²) time complexity

----------------------------------------------------
KEY INSIGHT / PATTERN:
----------------------------------------------------
Use HashSet

• HashSet stores unique elements automatically
• HashSet allows O(1) lookup using contains()
• Perfect for intersection problems

----------------------------------------------------
STEP-BY-STEP APPROACH:
----------------------------------------------------
1. Create a HashSet and store all elements of arr1
2. Create another HashSet to store the intersection
3. Traverse arr2
4. If element exists in first set → add to result set
5. Convert result set to an array and return

====================================================
CODE IMPLEMENTATION:
====================================================
*/

import java.util.*;

public class IntersectionOfTwoArrays {

    public static  int[] intersection(int[] arr1, int[] arr2) {

        // HashSet to store elements of first array
        HashSet<Integer> set = new HashSet<>();

        // HashSet to store intersection result (unique elements)
        HashSet<Integer> resSet = new HashSet<>();

        // Store all elements of arr1
        for (int i : arr1) {
            set.add(i);
        }

        // Check which elements of arr2 exist in arr1
        for (int i : arr2) {
            if (set.contains(i)) {
                resSet.add(i);
            }
        }

        // Convert HashSet to array
        int[] result = new int[resSet.size()];
        int k = 0;
        for (int x : resSet) {
            result[k++] = x;
        }

        return result;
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
        int[] a1 = {1, 2, 2, 1};
        int[] b1 = {2, 2};
        printArray(intersection(a1, b1));   // Expected: [2]

        System.out.println("\nTest Case 2:");
        int[] a2 = {4, 9, 5};
        int[] b2 = {9, 4, 9, 8, 4};
        printArray(intersection(a2, b2));   // Expected: [4, 9] (order may vary)

        System.out.println("\nTest Case 3:");
        int[] a3 = {1, 3, 5, 7};
        int[] b3 = {2, 4, 6};
        printArray(intersection(a3, b3));   // Expected: []

        System.out.println("\nTest Case 4:");
        int[] a4 = {1, 1, 1, 1};
        int[] b4 = {1};
        printArray(intersection(a4, b4));   // Expected: [1]
    }
}

/*----------------------------------------------------
TIME & SPACE COMPLEXITY:
----------------------------------------------------
Time Complexity  : O(n + m)
Space Complexity : O(n)

n → size of arr1
m → size of arr2

----------------------------------------------------
COMMON MISTAKES:
----------------------------------------------------
✘ Using nested loops (O(n²))
✘ Not removing duplicates
✘ Creating result array with wrong size
✘ Using ArrayList and manual duplicate checks

----------------------------------------------------
SIMILAR PROBLEMS:
----------------------------------------------------
• 350. Intersection of Two Arrays II
• 217. Contains Duplicate
• 1. Two Sum

----------------------------------------------------
WHAT YOU SHOULD LEARN:
----------------------------------------------------
✔ When uniqueness is required → use HashSet
✔ Intersection problems → hashing is optimal
✔ Always think about lookup time
*/
