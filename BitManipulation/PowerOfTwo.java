/*
 Problem: Power of Two (LeetCode 231)

 Given an integer n, determine whether it is a power of two.

 Approach (Bit Manipulation):
 - A power of two has exactly one set bit (1) in binary
 - Use n & (n - 1) to remove the rightmost set bit
 - If the result is 0, n has only one set bit
 - Check n > 0 to exclude zero and negative numbers

 Complexity:
 - Time: O(1)
 - Space: O(1)

 Key Idea:
 - n & (n - 1) removes the rightmost set bit
 - A power of two contains exactly one set bit
 */
package BitManipulation;

public class PowerOfTwo {

    public static boolean isPowerOfTwo(int n) {

        // Power of two must be positive
        // It must also contain exactly one set bit
        return n > 0 && (n & (n - 1)) == 0;
    }

    public static void main(String[] args) {

        System.out.println(isPowerOfTwo(1));
        System.out.println(isPowerOfTwo(16));
        System.out.println(isPowerOfTwo(3));
        System.out.println(isPowerOfTwo(0));
    }
}
