/*
 Problem: Missing Number (LeetCode 268)

 Given an array containing n distinct numbers from 0 to n,
 find the only number missing from the array.

 Approach (XOR):
 - Initialize result with nums.length
 - Traverse the array
 - XOR the current index and array element with result
 - Duplicate numbers cancel each other because a ^ a = 0
 - The remaining number is the missing number

 Complexity:
 - Time: O(n)
 - Space: O(1)

 Key Idea:
 - a ^ a = 0
 - a ^ 0 = a
 - XOR cancels all existing numbers, leaving the missing number
 */
package BitManipulation;

public class MissingNumber {

    public static int missingNumber(int[] nums) {

        int result = nums.length;

        // XOR indices and array elements
        for (int i = 0; i < nums.length; i++) {
            result = result ^ i ^ nums[i];
        }
        return result;
    }

    public static void main(String[] args) {

        int[] nums = {3, 0, 1};

        System.out.println(missingNumber(nums));
    }
}
