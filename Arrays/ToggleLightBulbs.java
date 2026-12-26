/*
 Problem: Toggle light bulbs based on the given array.
 All 100 bulbs are initially switched OFF.

 Approach:
 - Create a boolean array to track the state of each bulb.
 - Initially, all bulbs are OFF (false).
 - Traverse the given list of bulb numbers.
 - Toggle the corresponding bulb:
   - If OFF, switch it ON.
   - If ON, switch it OFF.
 - Traverse the boolean array from 1 to 100.
 - Add the numbers of all ON bulbs to the result list.

 Complexity:
 - Time: O(n + 100), where n is the input list size.
 - Space: O(100) for the boolean array and result list.

 Key Idea:
 - Each occurrence toggles the bulb's state.
 - Therefore, a bulb remains ON if it appears an odd number
   of times and OFF if it appears an even number of times.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ToggleLightBulbs {

    public static List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        boolean[] isOn = new boolean[101];

        // Toggle the state of each bulb
        for (int bulb : bulbs) {
            isOn[bulb] = !isOn[bulb];
        }

        List<Integer> result = new ArrayList<>();

        // Collect all bulbs that are ON
        for (int i = 1; i <= 100; i++) {
            if (isOn[i]) {
                result.add(i);
            }
        }

        return result;
    }

    public static void main(String[] args) {

        List<Integer> bulbs = Arrays.asList(10, 30, 20, 10);

        List<Integer> result = toggleLightBulbs(bulbs);

        System.out.println("Bulbs that are ON: " + result);
    }
}
