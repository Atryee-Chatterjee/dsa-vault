/*
 Problem: Set Mismatch (LeetCode 645)

 Given an array containing numbers from 1 to n,
 one number is repeated and another number is missing.

 Return the duplicate and missing numbers.

 Approach (XOR + Bit Manipulation):
 - XOR all array elements and numbers from 1 to n
 - The result contains duplicate ^ missing
 - Find the rightmost set bit using xor & -xor
 - Divide numbers into two groups based on that bit
 - XOR each group to obtain the two candidates
 - Check the original array to identify the duplicate

 Complexity:
 - Time: O(n)
 - Space: O(1)

 Key Idea:
 - XOR cancels matching numbers
 - A differing bit separates the duplicate and missing numbers
 */

public class SetMismatch {

    public static int[] findErrorNums(int[] nums) {

        int n = nums.length;
        int xor = 0;

        // XOR array elements and numbers from 1 to n
        for (int i = 0; i < n; i++) {
            xor = xor ^ nums[i] ^ (i + 1);
        }

        // Find the rightmost set bit
        int setBit = xor & -xor;

        int a = 0;
        int b = 0;

        // Divide numbers into two groups using the set bit
        for (int i = 0; i < n; i++) {

            if ((nums[i] & setBit) != 0) {
                a = a ^ nums[i];
            } else {
                b = b ^ nums[i];
            }

            if (((i + 1) & setBit) != 0) {
                a = a ^ (i + 1);
            } else {
                b = b ^ (i + 1);
            }
        }

        // Identify which candidate is the duplicate
        for (int num : nums) {
            if (num == a) {
                return new int[]{a, b};
            }
        }
        return new int[]{b, a};
    }

    public static void main(String[] args) {

        int[] nums = {1, 2, 2, 4};

        int[] result = findErrorNums(nums);

        System.out.println("Duplicate: " + result[0]);
        System.out.println("Missing: " + result[1]);
    }
}

