/*
 Problem: Convert a Roman numeral string into an integer.

 Approach:
 - Assign a numerical value to each Roman symbol.
 - Traverse the string from left to right.
 - If the current symbol's value is smaller than the next
   symbol's value, subtract it from the result.
 - Otherwise, add its value to the result.

 Complexity:
 - Time: O(n), where n is the length of the string.
 - Space: O(1), as no extra data structure is used.

 Key Idea:
 - Subtract smaller values appearing before larger values.
 - Example: IV = 5 - 1 = 4
 */
package Strings;

public class RomanToInteger {

    public static int romanToInt(String s) {
        int result = 0;

        for (int i = 0; i < s.length(); i++) {

            int current = getValue(s.charAt(i));

            // Check if the next symbol has a greater value
            if (i + 1 < s.length() &&
                current < getValue(s.charAt(i + 1))) {

                result -= current;

            } else {
                result += current;
            }
        }
        return result;
    }

    // Returns the integer value of a Roman symbol
    public static int getValue(char ch) {
        switch (ch) {
            case 'I': return 1;
            case 'V': return 5;
            case 'X': return 10;
            case 'L': return 50;
            case 'C': return 100;
            case 'D': return 500;
            case 'M': return 1000;
            default: return 0;
        }
    }

    public static void main(String[] args) {
        System.out.println(romanToInt("III"));     // 3
        System.out.println(romanToInt("LVIII"));   // 58
        System.out.println(romanToInt("MCMXCIV")); // 1994
    }
}
