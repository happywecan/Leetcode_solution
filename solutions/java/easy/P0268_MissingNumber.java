/**
 * LeetCode 268: Missing Number.
 *
 * Problem: https://leetcode.com/problems/missing-number/
 * Difficulty: Easy
 *
 * Time: O(n), where n is nums.length (one pass to sum the array).
 * Space: O(1), using only a few integer variables.
 */
public class P0268_MissingNumber {
    public int missingNumber(int[] nums) {
        // 陣列長度是 n，代表原本應該包含 0 到 n 這 (n + 1) 個數字，只是其中少了 1 個。
        int n = nums.length;

        // 利用等差級數公式算出「0 + 1 + 2 + ... + n」原本應該有的總和。
        // 例如 n = 3 時，0 + 1 + 2 + 3 = 3 * 4 / 2 = 6。
        int expectedSum = n * (n + 1) / 2;

        // 把陣列裡實際存在的數字全部加起來。
        int actualSum = 0;
        for (int i = 0; i < nums.length; i++) {
            actualSum += nums[i];
        }

        // 「應有的總和」減去「實際的總和」，剩下的差額就是缺少的那一個數字。
        int missing = expectedSum - actualSum;
        return missing;
    }

    public static void main(String[] args) {
        P0268_MissingNumber solution = new P0268_MissingNumber();

        System.out.println(solution.missingNumber(new int[] {3, 0, 1}));                   // Expected: 2
        System.out.println(solution.missingNumber(new int[] {0, 1}));                      // Expected: 2
        System.out.println(solution.missingNumber(new int[] {9, 6, 4, 2, 3, 5, 7, 0, 1})); // Expected: 8
        System.out.println(solution.missingNumber(new int[] {1}));                         // Expected: 0
    }
}
