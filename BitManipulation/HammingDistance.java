/*
 Problem: Hamming Distance (LeetCode 461)

 Given two integers x and y, return the number of positions
 where their corresponding binary bits are different.

 Approach (XOR + Count Set Bits):
 - Perform XOR between x and y
 - XOR produces 1 wherever corresponding bits are different
 - Count the number of set bits (1s) in the XOR result
 - Use n & (n - 1) to remove the rightmost set bit
 - Count how many times this operation is performed

 Complexity:
 - Time: O(k), where k is the number of set bits in XOR result
 - Space: O(1)

 Key Idea:
 - XOR identifies different bits
 - n & (n - 1) removes the rightmost set bit
 */
package BitManipulation;

public class HammingDistance {

    public static int hammingDistance(int x, int y) {

        // Find positions where bits are different
        int xor = x ^ y;

        int count = 0;

        // Count the number of set bits
        while (xor != 0) {

            // Remove the rightmost set bit
            xor = xor & (xor - 1);

            count++;
        }
        return count;
    }

    public static void main(String[] args) {

        System.out.println(hammingDistance(1, 4));
        System.out.println(hammingDistance(3, 1));
    }
}

