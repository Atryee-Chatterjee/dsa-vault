/*
 Problem: Find the smallest index i such that
 s[i] == s[n - i - 1].

 Return -1 if no matching index exists.

 Approach:
 - Traverse the string from left to right.
 - For every index i, compare:
   - Character at index i.
   - Character at index n - i - 1.
 - If both characters are equal, return i.
 - If no matching characters are found, return -1.

 Complexity:
 - Time: O(n)
 - Space: O(1)

 Key Idea:
 - Use the formula n - i - 1 to access the character
   from the opposite end of the string.
 - Return immediately to get the smallest valid index.
 */
package Strings;

public class FirstMatchingCharacterFromBothEnds {

    public static int firstMatchingIndex(String s) {

        int n = s.length();

        for (int i = 0; i < n; i++) {

            if (s.charAt(i) == s.charAt(n - i - 1)) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        String s1 = "abcacb";
        System.out.println(firstMatchingIndex(s1)); // Output: 1

        String s2 = "abc";
        System.out.println(firstMatchingIndex(s2)); // Output: 1

        String s3 = "abcdab";
        System.out.println(firstMatchingIndex(s3)); // Output: -1
    }
}
