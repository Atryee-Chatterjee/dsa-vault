/*
Problem: Reverse Vowels of a String

Approach:
- Convert the given string into a character array
- Initialize two pointers, left at the beginning and right at the end
- Traverse the array using the two-pointer approach
- If the left character is not a vowel, move the left pointer forward
- If the right character is not a vowel, move the right pointer backward
- If both characters are vowels, swap them
- Move both pointers towards the center after swapping
- Convert the character array back into a string and return it

Complexity:
Time: O(n)
Space: O(n)
Here, n is the length of the string.

Key Idea:
- Use the two-pointer technique to reverse only the vowels
- Keep all consonants in their original positions
- Use isVowel() to identify both uppercase and lowercase vowels
- Swap vowels from opposite ends until the pointers meet
*/
package Strings;

public class ReverseVowels {
    public String reverseVowels(String s) {
        char[] arr = s.toCharArray();

        int left = 0, right = s.length() - 1;

        while (left < right) {

            if (!isVowel(arr[left])) {
                left++;
            }
            else if (!isVowel(arr[right])) {
                right--;
            }
            else {
                char temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;

                left++;
                right--;
            }
        }
        return new String(arr);
    }

    public boolean isVowel(char ch) {
        return "aeiouAEIOU".indexOf(ch) != -1;
    }

    public static void main(String[] args) {
        ReverseVowels obj = new ReverseVowels();

        String s1 = "hello";
        String s2 = "leetcode";

        System.out.println(obj.reverseVowels(s1)); // holle
        System.out.println(obj.reverseVowels(s2)); // leotcede
    }
}
