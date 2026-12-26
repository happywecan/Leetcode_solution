# 2026-12-26 Java + SQL Practice

## Java problem

- Number: 383
- Title: Ransom Note
- Link: https://leetcode.com/problems/ransom-note/
- Difficulty: Easy
- Language: Java
- Attempt type: guided practice

### Main idea

Think of `magazine` as a stock of letter tiles and `ransomNote` as the word you
want to build. Each letter in `magazine` can only be used once.

Because both strings contain only lowercase English letters (`'a'` to `'z'`),
we can count how many times each letter appears in `magazine` using an `int[26]`
array, where `letter - 'a'` maps `'a'` to `0`, `'b'` to `1`, ..., `'z'` to `25`.

For `ransomNote = "aa"`, `magazine = "aab"`:

```text
Count magazine ("aab") -> a: 2, b: 1
Use first 'a'          -> a: 1 (ok)
Use second 'a'         -> a: 0 (ok)
All needed letters satisfied -> true
```

For `ransomNote = "aa"`, `magazine = "ab"`:

```text
Count magazine ("ab")  -> a: 1, b: 1
Use first 'a'          -> a: 0 (ok)
Need second 'a'        -> a is 0 -> return false
```

### Final pattern

```java
int[] letterCounts = new int[26];

for (int i = 0; i < magazine.length(); i++) {
    int letterIndex = magazine.charAt(i) - 'a';
    letterCounts[letterIndex]++;
}

for (int i = 0; i < ransomNote.length(); i++) {
    int letterIndex = ransomNote.charAt(i) - 'a';
    boolean noLetterLeft = letterCounts[letterIndex] == 0;
    if (noLetterLeft) {
        return false;
    }
    letterCounts[letterIndex]--;
}

return true;
```

### Complexity

- Time: O(m + n), where `m` is `ransomNote.length()` and `n` is `magazine.length()`
- Space: O(1), because the frequency array always has fixed length 26

### Mistakes to avoid

- Do not just check whether a letter exists in `magazine`; if `ransomNote` needs
  two `'a'`s and `magazine` only has one, it must return `false`.
- Make sure to count `magazine` first and subtract while reading `ransomNote`,
  not the other way around (extra unused letters in `magazine` are allowed).
- Convert a lowercase letter to an array index with `ch - 'a'`, not using `ch`
  directly (the ASCII code of `'a'` is `97`, which would go out of bounds in an
  array of size `26`).

## SQL problem

- Number: 1378
- Title: Replace Employee ID With The Unique Identifier
- Link: https://leetcode.com/problems/replace-employee-id-with-the-unique-identifier/
- Difficulty: Easy
- Language: SQL (MySQL)
- Attempt type: guided practice

### Main idea

We want to list every employee's `name` along with their `unique_id` from
`EmployeeUNI`. Some employees do not have an entry in `EmployeeUNI`, and for
those employees we still must keep them in the output with `NULL` as
`unique_id`.

For example:

```text
Employees:   (1, Alice), (7, Bob), (11, Meir)
EmployeeUNI: (11, 2)

LEFT JOIN result:
  NULL | Alice
  NULL | Bob
     2 | Meir
```

Put `Employees` on the left side of a `LEFT JOIN` and match on `e.id = eu.id`.

### Final query

```sql
SELECT
    eu.unique_id,
    e.name
FROM Employees AS e
LEFT JOIN EmployeeUNI AS eu
    ON e.id = eu.id;
```

### SQL concept

`LEFT JOIN` preserves all rows from the left table (`Employees`) and fills
columns from the right table (`EmployeeUNI`) with `NULL` whenever no matching
row exists.

### Mistakes to avoid

- Using `INNER JOIN` (or plain `JOIN`) drops employees who do not have a
  `unique_id`, which fails the requirement to show `NULL` for them.
- Putting `EmployeeUNI` on the left of `LEFT JOIN` would only keep employees
  who already have a `unique_id`.
- Always qualify `id` with table aliases (`e.id = eu.id`) because both tables
  have an `id` column.
