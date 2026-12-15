/*
 Problem: Replace All Digits with Characters (LeetCode 1844)

 Given a string containing lowercase letters at even indices
 and digits at odd indices, replace every digit with the
 character obtained by shifting the previous character.

 Approach (Character Array):
 - Convert the string into a character array
 - Traverse odd indices using i += 2
 - Convert the digit into an integer using s[i] - '0'
 - Add the digit to the previous character
 - Replace the digit with the resulting character
 - Return the modified character array as a string

 Complexity:
 - Time: O(n)
 - Space: O(n) (character array)

 Key Idea:
 - Characters can be shifted using ASCII values
 - Subtracting '0' converts a digit character into an integer
 */
package Strings;

public class ReplaceAllDigitsWithCharacters {

    public static String replaceDigits(String s) {

        // Convert string into character array
        char[] ch = s.toCharArray();

        // Traverse odd indices
        for (int i = 1; i < ch.length; i += 2) {

            // Convert digit character into integer
            int digit = ch[i] - '0';

            // Shift previous character and replace the digit
            ch[i] = (char) (ch[i - 1] + digit);
        }
        return new String(ch);
    }

    public static void main(String[] args) {

        System.out.println(replaceDigits("a1c1e1"));
        System.out.println(replaceDigits("a1b2c3d4"));
    }
}

