/*
 Problem: Convert a given column number into its
          corresponding Excel column title.

 Approach:
 - Use a StringBuilder to store the result.
 - Subtract 1 from columnNumber to handle 1-based indexing.
 - Find the remainder using % 26.
 - Convert the remainder into an uppercase character.
 - Divide columnNumber by 26 and repeat.
 - Reverse the result before returning.

 Complexity:
 - Time: O(log26(n))
 - Space: O(log26(n))

 Key Idea:
 - Excel columns follow a 1-based numbering system.
 - A = 1, B = 2, ..., Z = 26.
 */
package Strings;

class Solution {
    public String convertToTitle(int columnNumber) {

        StringBuilder result = new StringBuilder();

        while (columnNumber > 0) {

            columnNumber--;

            int remainder = columnNumber % 26;

            char ch = (char) ('A' + remainder);

            result.append(ch);

            columnNumber /= 26;
        }
        return result.reverse().toString();
    }

    public static void main(String[] args) {

        int columnNumber = 701;

        Solution obj = new Solution();

        String result = obj.convertToTitle(columnNumber);

        System.out.println("Column Title: " + result);
    }
}

