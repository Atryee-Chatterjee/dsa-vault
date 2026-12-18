/*
 Problem: Convert an Excel column title into its corresponding number.

 Approach:
 - Treat the column title as a base-26 number.
 - Each character represents a value from 1 to 26.
 - Multiply the current result by 26 and add the
   value of the current character.
 - Repeat for every character.

 Complexity:
 - Time: O(n), where n is the length of the string.
 - Space: O(1), as no extra data structure is used.

 Key Idea:
 - A = 1, B = 2, ..., Z = 26
 - AB = (1 * 26) + 2 = 28
 */
package Strings;

public class titleToNumber {
    public static int titleToNumber(String columnTitle) {

        int result = 0;

        for (int i = 0; i < columnTitle.length(); i++) {

            // Convert character into a value from 1 to 26
            int value = columnTitle.charAt(i) - 'A' + 1;

            // Base-26 conversion
            result = result * 26 + value;
        }
        return result;
    }

    public static void main(String[] args) {

        System.out.println(titleToNumber("A"));  // 1
        System.out.println(titleToNumber("AB")); // 28
        System.out.println(titleToNumber("ZY")); // 701
    }
}
