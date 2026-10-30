/**
 * LeetCode 709: To Lower Case.
 *
 * Problem: https://leetcode.com/problems/to-lower-case/
 * Difficulty: Easy
 *
 * Time: O(n), where n is the length of the input string.
 * Space: O(n), because the returned String is a new value.
 */
public class P0709_ToLowerCase {
    public String toLowerCase(String s) {
        // Java's built-in method changes every uppercase English letter to lowercase.
        // It leaves lowercase letters, digits, and symbols unchanged.
        return s.toLowerCase();
    }

    public static void main(String[] args) {
        P0709_ToLowerCase solution = new P0709_ToLowerCase();

        System.out.println(solution.toLowerCase("Hello"));       // Expected: hello
        System.out.println(solution.toLowerCase("here"));        // Expected: here
        System.out.println(solution.toLowerCase("LOVELY"));      // Expected: lovely
        System.out.println(solution.toLowerCase("Java-709!"));   // Expected: java-709!
    }
}
