/*
 Problem: Find the minimum number of deletions required
 so that the string contains at most k distinct characters.

 Approach:
 - Count the frequency of each character using an array.
 - Store the frequencies of all distinct characters.
 - Sort the frequencies in ascending order.
 - Remove characters with the smallest frequencies first.
 - Stop when the number of distinct characters becomes k.

 Complexity:
 - Time: O(n + 26 log 26) = O(n)
 - Space: O(1), since we use a fixed-size array of 26.

 Key Idea:
 - To minimize deletions, remove the characters
   that occur the fewest times first.
 */
package Strings;

import java.util.Arrays;

public class MinimumDeletionsForKDistinctCharacters {

    public static int minDeletion(String s, int k) {

        int[] freq = new int[26];

        // Count frequency of each character
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        // Store frequencies of distinct characters
        int[] frequencies = new int[26];
        int count = 0;

        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                frequencies[count++] = freq[i];
            }
        }

        // Sort frequencies in ascending order
        Arrays.sort(frequencies, 0, count);

        int deletions = 0;
        int distinct = count;

        // Remove characters with the smallest frequencies
        for (int i = 0; distinct > k; i++) {
            deletions += frequencies[i];
            distinct--;
        }

        return deletions;
    }

    public static void main(String[] args) {

        String s1 = "abc";
        int k1 = 2;
        System.out.println(minDeletion(s1, k1)); // Output: 1

        String s2 = "aabb";
        int k2 = 2;
        System.out.println(minDeletion(s2, k2)); // Output: 0

        String s3 = "yyzzzz";
        int k3 = 1;
        System.out.println(minDeletion(s3, k3)); // Output: 2
    }
}
