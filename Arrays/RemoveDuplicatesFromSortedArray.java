/*
 Problem: Remove duplicates from a sorted array in-place
 and return the number of distinct elements.

 Approach (Two Pointers):
 - Use i to track the position of the last unique element.
 - Start j from index 1 to traverse the array.
 - If nums[j] is different from nums[i]:
   - Increment i.
   - Place nums[j] at nums[i].
 - Return i + 1 as the number of unique elements.

 Complexity:
 - Time: O(n)
 - Space: O(1)

 Key Idea:
 - Since the array is already sorted, duplicate elements
   appear next to each other.
 - We only need to compare the current element with
   the last unique element.
 */

public class RemoveDuplicatesFromSortedArray {

    public static int removeDuplicates(int[] nums) {

        if (nums.length == 0) {
            return 0;
        }

        int i = 0;

        for (int j = 1; j < nums.length; j++) {

            if (nums[j] != nums[i]) {
                i++;
                nums[i] = nums[j];
            }
        }

        return i + 1;
    }

    public static void main(String[] args) {

        int[] nums = {1, 1, 2, 2, 3, 4, 4};

        int k = removeDuplicates(nums);

        System.out.println("Number of unique elements: " + k);

        System.out.print("Updated array: ");

        for (int i = 0; i < k; i++) {
            System.out.print(nums[i] + " ");
        }
    }
}
