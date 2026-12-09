import java.util.Arrays;

/**
 * LeetCode 1480: Running Sum of 1d Array.
 * Problem: https://leetcode.com/problems/running-sum-of-1d-array/
 */
public class P1480_RunningSumOf1dArray {
    public int[] runningSum(int[] nums) {
        // Each answer needs the sum from the start through its own position.
        int[] result = new int[nums.length];
        int sum = 0;

        for (int i = 0; i < nums.length; i++) {
            // Keep the previous total, then include the current number.
            sum += nums[i];
            result[i] = sum;
        }

        return result;
    }

    public static void main(String[] args) {
        P1480_RunningSumOf1dArray solution = new P1480_RunningSumOf1dArray();

        System.out.println(Arrays.toString(solution.runningSum(new int[] {1, 2, 3, 4}))); // [1, 3, 6, 10]
        System.out.println(Arrays.toString(solution.runningSum(new int[] {3, 1, 2, 10, 1}))); // [3, 4, 6, 16, 17]
        System.out.println(Arrays.toString(solution.runningSum(new int[] {-2}))); // [-2]
    }
}
