# 2026-12-27 Java + SQL Practice

## Java problem

- Number: 268
- Title: Missing Number
- Link: https://leetcode.com/problems/missing-number/
- Difficulty: Easy
- Language: Java
- Attempt type: guided practice

### Main idea

The array has length `n` and holds `n` distinct numbers chosen from `0` to `n`.
That means out of the complete set `{0, 1, 2, ..., n}`, exactly one number is
missing.

Instead of sorting or creating a `HashSet`, compare two totals:

1. `expectedSum`: the sum of all numbers from `0` to `n`, which is `n * (n + 1) / 2`.
2. `actualSum`: the sum of every number currently in `nums`.

Their difference `expectedSum - actualSum` is the missing number.

For `nums = [3, 0, 1]`:

```text
n = 3
expectedSum = 0 + 1 + 2 + 3 = 3 * 4 / 2 = 6
actualSum   = 3 + 0 + 1 = 4
missing     = 6 - 4 = 2
```

### Final pattern

```java
int n = nums.length;
int expectedSum = n * (n + 1) / 2;

int actualSum = 0;
for (int i = 0; i < nums.length; i++) {
    actualSum += nums[i];
}

int missing = expectedSum - actualSum;
return missing;
```

### Complexity

- Time: O(n), because we visit each number in `nums` once
- Space: O(1), because we only store a few integer variables

### Mistakes to avoid

- Do not forget that `0` is included in the range `[0, n]`. If `nums = [1]`,
  `n = 1`, `expectedSum = 1`, `actualSum = 1`, and the missing number is `0`.
- Remember that `n` is `nums.length` (the largest possible value), not
  `nums.length - 1`.
- If `n` were extremely large (bigger than this problem's constraint `n <= 10^4`),
  `n * (n + 1)` could overflow `int`; here `10^4 * 10001` safely fits in `int`.

## SQL problem

- Number: 1050
- Title: Actors and Directors Who Cooperated At Least Three Times
- Link: https://leetcode.com/problems/actors-and-directors-who-cooperated-at-least-three-times/
- Difficulty: Easy
- Language: SQL (MySQL)
- Attempt type: guided practice

### Main idea

Each row in `ActorDirector` represents one cooperation between an `actor_id`
and a `director_id` (at a unique `timestamp`).

We need pairs `(actor_id, director_id)` that appear at least 3 times:

```text
(1, 1) appears 3 times -> keep
(1, 2) appears 2 times -> skip
(2, 1) appears 2 times -> skip
```

Group rows by both `actor_id` and `director_id`, then keep only groups with
`COUNT(*) >= 3` using `HAVING`.

### Final query

```sql
SELECT
    actor_id,
    director_id
FROM ActorDirector
GROUP BY actor_id, director_id
HAVING COUNT(*) >= 3;
```

### SQL concept

`GROUP BY` can accept multiple columns to form groups per unique combination
(`actor_id, director_id`). Use `HAVING` (not `WHERE`) to filter based on an
aggregate function such as `COUNT(*)`.

### Mistakes to avoid

- Do not write `WHERE COUNT(*) >= 3`: `WHERE` filters individual rows before
  grouping, while `HAVING` filters groups after `GROUP BY`.
- Do not group by only `actor_id` or only `director_id`; we must count how many
  times a specific pair worked together.
- Do not return `COUNT(*)` in the `SELECT` list; the problem only asks for
  `actor_id` and `director_id`.
