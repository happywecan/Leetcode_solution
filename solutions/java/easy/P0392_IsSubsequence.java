/**
 * LeetCode 392: Is Subsequence.
 *
 * Problem: https://leetcode.com/problems/is-subsequence/
 * Difficulty: Easy
 *
 * Time: O(n), where n is the length of t (we scan t at most once).
 * Space: O(1), using only two index variables.
 */
public class P0392_IsSubsequence {
    public boolean isSubsequence(String s, String t) {
        // 用兩根手指分別指著 s（要找的目標字串）和 t（被搜尋的長字串），都從第 0 格開始。
        int sIndex = 0;
        int tIndex = 0;

        // 只要 s 還有字沒配對完，而且 t 也還沒掃描到結尾，就繼續往右比對。
        // 一旦 s 全部配對完，或 t 已經走到底，就可以停止迴圈。
        while (sIndex < s.length() && tIndex < t.length()) {
            char targetChar = s.charAt(sIndex);
            char currentChar = t.charAt(tIndex);

            boolean charactersMatch = targetChar == currentChar;
            if (charactersMatch) {
                // 在 t 裡面找到目前要找的字了，s 的手指才能往右移一格，準備找下一個字。
                sIndex++;
            }

            // 不管這一格有沒有配對成功，t 的手指都要往右移一格，
            // 因為子序列必須維持原本順序，不能回頭重複使用前面看過的字。
            tIndex++;
        }

        // 如果 sIndex 剛好走到 s.length()，代表 s 裡面的每一個字都依序在 t 裡找到了。
        // 即使 s 是空字串 ""，sIndex (0) == s.length() (0) 也會回傳 true。
        boolean allCharactersFound = sIndex == s.length();
        return allCharactersFound;
    }

    public static void main(String[] args) {
        P0392_IsSubsequence solution = new P0392_IsSubsequence();

        System.out.println(solution.isSubsequence("abc", "ahbgdc")); // Expected: true
        System.out.println(solution.isSubsequence("axc", "ahbgdc")); // Expected: false
        System.out.println(solution.isSubsequence("", "ahbgdc"));    // Expected: true
        System.out.println(solution.isSubsequence("abc", ""));       // Expected: false
    }
}
