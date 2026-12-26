/**
 * LeetCode 383: Ransom Note.
 *
 * Problem: https://leetcode.com/problems/ransom-note/
 * Difficulty: Easy
 *
 * Time: O(m + n), where m is ransomNote.length() and n is magazine.length().
 * Space: O(1), because the alphabet count array always has fixed size 26.
 */
public class P0383_RansomNote {
    public boolean canConstruct(String ransomNote, String magazine) {
        // 題目保證只有小寫英文字母 a~z，所以開一個長度 26 的陣列當作「字母庫存表」。
        // 0 號格子存 'a' 有幾個、1 號格子存 'b' 有幾個，依此類推。
        int[] letterCounts = new int[26];

        // 第一步：先把 magazine 裡所有可用的字母盤點一遍，放進庫存表。
        for (int i = 0; i < magazine.length(); i++) {
            char currentChar = magazine.charAt(i);
            // 透過減掉 'a'，把字元 'a'~'z' 對應成陣列索引 0~25。
            int letterIndex = currentChar - 'a';
            letterCounts[letterIndex]++;
        }

        // 第二步：逐一檢查 ransomNote 需要的每個字母，看看庫存夠不夠剪。
        for (int i = 0; i < ransomNote.length(); i++) {
            char neededChar = ransomNote.charAt(i);
            int letterIndex = neededChar - 'a';

            // 如果這個字母目前的庫存已經是 0，代表 magazine 沒有足夠的字能拼出來，直接回傳 false。
            boolean noLetterLeft = letterCounts[letterIndex] == 0;
            if (noLetterLeft) {
                return false;
            }

            // 每個字母在 magazine 裡只能用一次，用掉一個就把庫存扣 1。
            letterCounts[letterIndex]--;
        }

        // 整個 ransomNote 都順利扣完、沒有缺字，代表拼得出來。
        return true;
    }

    public static void main(String[] args) {
        P0383_RansomNote solution = new P0383_RansomNote();

        System.out.println(solution.canConstruct("a", "b"));     // Expected: false
        System.out.println(solution.canConstruct("aa", "ab"));   // Expected: false
        System.out.println(solution.canConstruct("aa", "aab"));  // Expected: true
        System.out.println(solution.canConstruct("", "abc"));    // Expected: true
    }
}
