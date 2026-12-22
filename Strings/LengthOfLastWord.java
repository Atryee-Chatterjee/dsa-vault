/*
 Problem: Find the length of the last word in a given string.

 Approach:
 - Start traversing the string from the last index.
 - Skip all trailing spaces.
 - Count characters until another space is encountered.
 - Return the count.

 Complexity:
 - Time: O(n)
 - Space: O(1)

 Key Idea:
 - Traverse backwards to avoid unnecessary processing
   of words that appear before the last word.
 */
package Strings;

public class LengthOfLastWord {
    public int lengthOfLastWord(String s) {

        int i = s.length() - 1;
        int count = 0;

        // Skip trailing spaces
        while (i >= 0 && s.charAt(i) == ' ') {
            i--;
        }

        // Count characters of the last word
        while (i >= 0 && s.charAt(i) != ' ') {
            count++;
            i--;
        }
        return count;
    }

    public static void main(String[] args) {
        String s = "   fly me   to   the moon  ";

        LengthOfLastWord obj = new LengthOfLastWord();

        int result = obj.lengthOfLastWord(s);

        System.out.println("Length of Last Word: " + result);
    }
}
