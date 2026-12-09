# 2026-10-31 Java + SQL Practice

## Java problem

- Number: 67
- Title: Add Binary
- Link: https://leetcode.com/problems/add-binary/
- Difficulty: Easy
- Language: Java
- Attempt type: guided practice

### Main idea

Binary addition follows the same right-to-left direction as ordinary addition.
At each position, add the digit from `a`, the digit from `b`, and the carry
from the previous position.

For `"11" + "1"`:

```text
rightmost: 1 + 1 + carry 0 = 2  -> write 0, carry 1
next:      1 + 0 + carry 1 = 2  -> write 0, carry 1
final carry:                         write 1
result: 100
```

`StringBuilder` is useful because we repeatedly add digits to a result. The
digits are found from right to left, so call `reverse()` once at the end.

### Final pattern

```java
while (firstIndex >= 0 || secondIndex >= 0 || carry != 0) {
    int sum = carry;
    // Add available digits, append sum % 2, then keep sum / 2 as carry.
}
```

### Complexity

- Time: O(max(m, n))
- Space: O(max(m, n))

### Mistakes to avoid

- Do not stop when both indexes finish if `carry` is still `1`.
- Convert a binary character with `character - '0'`; the character `'1'` is not
  the same thing as integer `1`.
- The built string is backwards until `reverse()` is called.

## SQL problem

- Number: 1527
- Title: Patients With a Condition
- Link: https://leetcode.com/problems/patients-with-a-condition/
- Difficulty: Easy
- Language: SQL (MySQL)
- Attempt type: guided practice

### Main idea

We need a condition code that starts with `DIAB1`. In the `conditions` text,
the code may be the first code or may come after a space:

```text
DIAB100 MYOP      -> starts with DIAB1
ACNE DIAB100      -> has " DIAB1" after a space
```

`LIKE` compares text to a pattern. `%` means "any number of characters," so
`'DIAB1%'` means "starts with DIAB1." The second pattern, `'% DIAB1%'`, covers
the code in a later space-separated position.

### Final query

```sql
SELECT patient_id, patient_name, conditions
FROM Patients
WHERE conditions LIKE 'DIAB1%'
   OR conditions LIKE '% DIAB1%';
```

### SQL concept

Use `LIKE` with `%` for prefix pattern matching. Use `OR` because either valid
location of the diabetes code should keep the patient.

### Mistakes to avoid

- `LIKE '%DIAB1%'` is too broad: it could match `XDIAB100`, which is not a
  code beginning at a valid boundary.
- Keep the space in `'% DIAB1%'`; it ensures this match begins after a code
  separator.
- Use `OR`, not `AND`: a code cannot be both the first code and a later code
  in the same position.
