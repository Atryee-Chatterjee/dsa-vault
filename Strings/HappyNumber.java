/*
 Problem: Determine whether a number is a Happy Number.

 Approach:
 - Use slow and fast pointers to detect a cycle.
 - Slow pointer moves one step at a time.
 - Fast pointer moves two steps at a time.
 - Each step calculates the sum of squares of the digits.
 - If fast reaches 1, the number is happy.
 - If slow and fast meet before reaching 1, a cycle exists.

 Complexity:
 - Time: O(log n) per digit-square transformation,
         with a bounded number of transformations.
 - Space: O(1)

 Key Idea:
 - Floyd's Cycle Detection algorithm helps detect an
   endless cycle without using a HashSet.
 */
package Strings;

public class HappyNumber {
    public int sumOfSquares(int n) {

        int sum = 0;

        while (n > 0) {
            int digit = n % 10;
            sum += digit * digit;
            n /= 10;
        }

        return sum;
    }

    public boolean isHappy(int n) {

        int slow = n;
        int fast = n;

        do {
            slow = sumOfSquares(slow);
            fast = sumOfSquares(sumOfSquares(fast));

        } while (slow != fast);

        return slow == 1;
    }

    public static void main(String[] args) {

        int n = 19;

        HappyNumber obj = new HappyNumber();

        boolean result = obj.isHappy(n);

        System.out.println("Is Happy Number: " + result);
    }
}
