/*
Problem: Check whether two strings are isomorphic.

Approach:
- Use two HashMaps to maintain character mappings.
- Map each character of s to the corresponding character of t.
- Also maintain the reverse mapping from t to s.
- If an existing mapping conflicts, return false.
- If all mappings are valid, return true.

Complexity:
- Time: O(n)
- Space: O(k), where k is the number of distinct characters.

Key Idea:
- Each character must map to exactly one character.
- Two different characters cannot map to the same character.
*/
package Strings;

import java.util.HashMap;

public class IsomorphicStrings {
    public static boolean isIsomorphic(String s, String t) {

        if (s.length() != t.length()) {
            return false;
        }

        HashMap<Character, Character> mapST = new HashMap<>();
        HashMap<Character, Character> mapTS = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {

            char ch1 = s.charAt(i);
            char ch2 = t.charAt(i);

            // Check mapping from s to t
            if (mapST.containsKey(ch1)) {
                if (mapST.get(ch1) != ch2) {
                    return false;
                }
            } else {
                mapST.put(ch1, ch2);
            }

            // Check reverse mapping from t to s
            if (mapTS.containsKey(ch2)) {
                if (mapTS.get(ch2) != ch1) {
                    return false;
                }
            } else {
                mapTS.put(ch2, ch1);
            }
        }
        return true;
    }

    public static void main(String[] args) {

        System.out.println(isIsomorphic("egg", "add"));    // true
        System.out.println(isIsomorphic("foo", "bar"));    // false
        System.out.println(isIsomorphic("paper", "title")); // true
    }
}
