
import java.util.Arrays;

class Solution {

    public boolean makesquare(int[] matchsticks) {

        int n = matchsticks.length;

        if (n < 4) {
            return false;
        }

        int sum = 0;

        for (int x : matchsticks) {
            sum += x;
        }

        if (sum % 4 != 0) {
            return false;
        }

        int side = sum / 4;

        Arrays.sort(matchsticks);

       
        for (int i = 0; i < n / 2; i++) {
            int temp = matchsticks[i];
            matchsticks[i] = matchsticks[n - 1 - i];
            matchsticks[n - 1 - i] = temp;
        }

        if (matchsticks[0] > side) {
            return false;
        }

        int[] sides = new int[4];

        return solve(matchsticks, sides, 0, side);
    }

    private boolean solve(int[] arr, int[] sides,
                          int index, int target) {

        if (index == arr.length) {
            return sides[0] == target &&
                   sides[1] == target &&
                   sides[2] == target &&
                   sides[3] == target;
        }

        for (int i = 0; i < 4; i++) {

            if (sides[i] + arr[index] <= target) {

                sides[i] += arr[index];

                if (solve(arr, sides, index + 1, target)) {
                    return true;
                }

                sides[i] -= arr[index];
            }

            
            if (sides[i] == 0) {
                break;
            }
        }

        return false;
    }
}
