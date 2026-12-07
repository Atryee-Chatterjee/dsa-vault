/*
 Problem: Plus One (LeetCode 66)

 Given an array of digits representing a large integer,
 increment the integer by one and return the resulting array.

 Approach:
 - Traverse the array from right to left
 - If the current digit is less than 9, increment it and return
 - If the digit is 9, change it to 0 and continue to the previous digit
 - If all digits are 9, create a new array of size n + 1
 - Set the first element of the new array to 1

 Complexity:
 - Time: O(n)
 - Space: O(1) in normal cases
 - Space: O(n) when a new array is required

 Key Idea:
 - Handle carry when a digit becomes 10
 - Modify the original array whenever possible
 */
import java.util.Arrays;

public class PlusOne {

    public static int[] plusOne(int[] digits) {

        // Traverse from the last digit
        for (int i = digits.length - 1; i >= 0; i--) {

            // If digit is less than 9, increment and return
            if (digits[i] < 9) {
                digits[i]++;
                return digits;
            }

            // If digit is 9, change it to 0 (carry)
            digits[i] = 0;
        }

        // All digits were 9, create a new array
        int[] result = new int[digits.length + 1];

        // Set the first digit to 1
        result[0] = 1;

        return result;
    }

    public static void main(String[] args) {

        int[] digits = {9, 9, 9};

        int[] result = plusOne(digits);

        System.out.println(Arrays.toString(result));
    }
}
