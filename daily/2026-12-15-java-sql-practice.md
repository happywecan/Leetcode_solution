# 2026-12-15 Java + SQL Practice

## Java problem

- Number: 392
- Title: Is Subsequence
- Link: https://leetcode.com/problems/is-subsequence/
- Difficulty: Easy
- Language: Java
- Attempt type: guided practice

### Main idea

Use two indexes (`sIndex` and `tIndex`) starting from `0` to walk through both
strings from left to right.

Whenever the current character in `t` matches the target character we are
waiting for in `s`, move `sIndex` forward by 1. Move `tIndex` forward by 1 on
every step because we can only scan `t` forward to preserve order.

For `s = "abc"`, `t = "ahbgdc"`:

```text
tIndex=0 ('a') == sIndex=0 ('a') -> match! sIndex becomes 1
tIndex=1 ('h') != sIndex=1 ('b') -> skip
tIndex=2 ('b') == sIndex=1 ('b') -> match! sIndex becomes 2
tIndex=3 ('g') != sIndex=2 ('c') -> skip
tIndex=4 ('d') != sIndex=2 ('c') -> skip
tIndex=5 ('c') == sIndex=2 ('c') -> match! sIndex becomes 3
```

At the end, `sIndex == s.length()` (`3 == 3`), so every character of `s` was
found in order and the answer is `true`.

### Final pattern

```java
while (sIndex < s.length() && tIndex < t.length()) {
    char targetChar = s.charAt(sIndex);
    char currentChar = t.charAt(tIndex);

    boolean charactersMatch = targetChar == currentChar;
    if (charactersMatch) {
        sIndex++;
    }
    tIndex++;
}
return sIndex == s.length();
```

### Complexity

- Time: O(n), where `n` is the length of `t` (at most one pass through `t`)
- Space: O(1), using only two index variables

### Mistakes to avoid

- Do not use `||` in the `while` condition: if either string finishes, calling
  `charAt()` on that string would cause `StringIndexOutOfBoundsException`.
- Only increment `sIndex` when the characters match; always increment `tIndex`
  on every loop iteration.
- Do not forget edge cases such as `s = ""` (empty string is always a
  subsequence, so it should return `true`). Checking `sIndex == s.length()`
  handles this naturally.

## SQL problem

- Number: 2356
- Title: Number of Unique Subjects Taught by Each Teacher
- Link: https://leetcode.com/problems/number-of-unique-subjects-taught-by-each-teacher/
- Difficulty: Easy
- Language: SQL (MySQL)
- Attempt type: guided practice

### Main idea

Each row in `Teacher` records that a teacher teaches a subject in a specific
department. A teacher may teach the same `subject_id` in more than one
department (`dept_id`).

For example, if teacher `1` has rows `(1, 2, 3)`, `(1, 2, 4)`, and `(1, 3, 3)`:

```text
teacher_id = 1 -> subjects seen: 2, 2, 3 -> unique subjects: {2, 3} -> cnt = 2
```

Group rows by `teacher_id` first, then use `COUNT(DISTINCT subject_id)` to count
each subject only once per teacher.

### Final query

```sql
SELECT
    teacher_id,
    COUNT(DISTINCT subject_id) AS cnt
FROM Teacher
GROUP BY teacher_id;
```

### SQL concept

`GROUP BY teacher_id` aggregates rows per teacher, and
`COUNT(DISTINCT subject_id)` removes duplicate subject IDs inside each group
before counting.

### Mistakes to avoid

- Using `COUNT(*)` or `COUNT(subject_id)` without `DISTINCT` overcounts when a
  teacher teaches the same subject across multiple departments.
- Do not forget the column alias `AS cnt` required by the problem output schema.
- Do not group by `dept_id`; we want one result row per teacher, not per
  teacher-department pair.
