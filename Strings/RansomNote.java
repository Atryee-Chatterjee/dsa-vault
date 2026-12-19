/*
 Problem: Check if ransomNote can be constructed using
          the characters available in magazine.

 Approach:
 - Create a frequency array of size 26.
 - Count the frequency of each character in magazine.
 - Traverse ransomNote and decrease the corresponding frequency.
 - If any character frequency becomes 0 before use, return false.
 - If all characters are available, return true.

 Complexity:
 - Time: O(m + n)
 - Space: O(1)

 Note:
 - Each character in magazine can be used only once.
 - Frequency array stores counts of lowercase English letters.
 */
package Strings;

public class RansomNote {
    public boolean canConstruct(String ransomNote, String magazine) {

        int[] freq = new int[26];

        // Count characters in magazine
        for (int i = 0; i < magazine.length(); i++) {
            freq[magazine.charAt(i) - 'a']++;
        }

        // Check if ransomNote can be constructed
        for (int i = 0; i < ransomNote.length(); i++) {
            int index = ransomNote.charAt(i) - 'a';

            if (freq[index] == 0) {
                return false;
            }

            freq[index]--;
        }
        return true;
    }

    public static void main(String[] args) {
        String ransomNote = "aa";
        String magazine = "aab";

        RansomNote obj = new RansomNote();

        boolean result = obj.canConstruct(ransomNote, magazine);

        System.out.println("Can Construct: " + result);
    }
}

