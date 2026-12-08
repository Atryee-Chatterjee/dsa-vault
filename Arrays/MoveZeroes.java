
import java.util.Arrays;

/*
 Problem: Move Zeroes (LeetCode 283)

 Given an integer array, move all zeroes to the end
 while maintaining the relative order of non-zero elements.

 Approach (Two Pointers):
 - Use i to traverse the array
 - Use zeroIndex to track the next position for a non-zero element
 - If nums[i] is non-zero, swap it with nums[zeroIndex]
 - Increment zeroIndex after every non-zero element
 - This modifies the original array without using extra space

 Complexity:
 - Time: O(n)
 - Space: O(1)

 Key Idea:
 - Place all non-zero elements at the beginning
 - Zeroes automatically move towards the end
 - Maintain the relative order of non-zero elements
 */

public class MoveZeroes {

    public static void moveZeroes(int[] nums) {

        int zeroIndex = 0;

        // Traverse the array
        for (int i = 0; i < nums.length; i++) {

            // Check if the current element is non-zero
            if (nums[i] != 0) {

                // Swap non-zero element with zeroIndex position
                int temp = nums[i];
                nums[i] = nums[zeroIndex];
                nums[zeroIndex] = temp;

                zeroIndex++;
            }
        }
    }

    public static void main(String[] args) {

        int[] nums = {0, 1, 0, 3, 12};

        moveZeroes(nums);

        System.out.println(Arrays.toString(nums));
    }
}
