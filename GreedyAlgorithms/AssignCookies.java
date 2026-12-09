/*
 Problem: Assign Cookies (LeetCode 455)

 Given children with greed factors and cookies of different sizes,
 maximize the number of satisfied children.

 Approach (Greedy + Two Pointers):
 - Sort both arrays in ascending order
 - Use i to track children and j to track cookies
 - If cookie size is greater than or equal to greed factor,
   satisfy the child and move to the next child
 - Move to the next cookie in every iteration
 - Return the total number of satisfied children

 Complexity:
 - Time: O(n log n + m log m)
 - Space: O(1) auxiliary space for the matching process
   (excluding sorting implementation overhead)

 Key Idea:
 - Assign the smallest suitable cookie to each child
 - Save larger cookies for children with higher greed factors
 */
package GreedyAlgorithms;

import java.util.Arrays;

public class AssignCookies {

    public static int findContentChildren(int[] g, int[] s) {

        // Sort greed factors and cookie sizes
        Arrays.sort(g);
        Arrays.sort(s);

        int i = 0; // Child pointer
        int j = 0; // Cookie pointer

        // Traverse both arrays
        while (i < g.length && j < s.length) {

            // Check if the cookie can satisfy the child
            if (s[j] >= g[i]) {
                i++; // Child is satisfied
            }

            j++; // Move to the next cookie
        }

        // Return the number of satisfied children
        return i;
    }

    public static void main(String[] args) {

        int[] g = {1, 2, 3};
        int[] s = {1, 1};

        System.out.println(findContentChildren(g, s));
    }
}

