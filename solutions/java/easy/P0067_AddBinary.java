/**
 * LeetCode 67: Add Binary.
 *
 * Problem: https://leetcode.com/problems/add-binary/
 * Difficulty: Easy
 *
 * Time: O(max(m, n)), where m and n are the input lengths.
 * Space: O(max(m, n)) for the result builder.
 */
public class P0067_AddBinary {
    public String addBinary(String a, String b) {
        // 直式加法要「靠右對齊」，所以兩根手指都從字串最後一格（個位數）開始往左走。
        int firstIndex = a.length() - 1;
        int secondIndex = b.length() - 1;

        // carry 紀錄上一輪「滿 2 進 1」留下來的進位，一開始沒有進位所以是 0。
        int carry = 0;

        // 用 StringBuilder 像貼紙一樣一格一格把算好的位數接上去。
        StringBuilder result = new StringBuilder();

        // 只要「a 還沒走完」、「b 還沒走完」、或「還有進位沒寫完」，其中一個成立就要繼續算。
        // 索引 >= 0 代表手指還在字串格子內（掉到 -1 才算走完）。
        while (firstIndex >= 0 || secondIndex >= 0 || carry != 0) {
            // 這一輪的總和，先把上一輪傳過來的進位放進來。
            int sum = carry;

            boolean hasDigitInA = firstIndex >= 0;
            if (hasDigitInA) {
                // 取出字元 '0' 或 '1'，減掉 '0' 才會變成真正能算加法的整數 0 或 1。
                char firstChar = a.charAt(firstIndex);
                int firstDigit = firstChar - '0';
                sum += firstDigit;

                // 算完這一格，手指往左移一格。
                firstIndex--;
            }

            boolean hasDigitInB = secondIndex >= 0;
            if (hasDigitInB) {
                char secondChar = b.charAt(secondIndex);
                int secondDigit = secondChar - '0';
                sum += secondDigit;

                // 算完這一格，手指往左移一格。
                secondIndex--;
            }

            // 二進位滿 2 進 1：
            // sum 可能是 0、1、2、3。
            // 除以 2 的餘數（sum % 2）就是這一位要留下的數字（0 或 1）。
            int currentDigit = sum % 2;
            result.append(currentDigit);

            // 除以 2 的商（sum / 2）就是給左邊下一位的進位（sum >= 2 時會進 1）。
            carry = sum / 2;
        }

        // 因為我們是從右往左算、再一路往後面 append，拼出來的結果是倒過來的，
        // 所以最後要 reverse() 翻轉回正常順序。
        return result.reverse().toString();
    }

    public static void main(String[] args) {
        P0067_AddBinary solution = new P0067_AddBinary();

        System.out.println(solution.addBinary("11", "1"));      // Expected: 100
        System.out.println(solution.addBinary("1010", "1011")); // Expected: 10101
        System.out.println(solution.addBinary("0", "0"));       // Expected: 0
    }
}
