# 2026-10-28 Java + SQL Practice

## Java syntax quick review

### 1. Variables and basic types

```java
int count = 3;          // whole number
double price = 19.5;    // decimal number
boolean isReady = true; // true or false
char letter = 'A';      // one character: single quotes
String word = "Java";   // text: double quotes
```

`String` is an object, so use methods with a dot: `word.length()` and
`word.toLowerCase()`. Strings cannot be changed in place; a method returns a
new `String` instead.

### 2. Arrays and loops

```java
int[] numbers = {4, 7, 9};

for (int index = 0; index < numbers.length; index++) {
    System.out.println(numbers[index]);
}
```

Array indexes start at `0`. The condition must use `< numbers.length`, not
`<=`, or the last iteration will access an index that does not exist.

### 3. Methods and `return`

```java
public int add(int first, int second) {
    return first + second;
}
```

The type before the method name tells Java what comes back. A method declared
as `void` performs an action but returns no value.

### 4. Class and `main`

```java
public class Example {
    public static void main(String[] args) {
        Example solution = new Example();
        System.out.println(solution.add(2, 3));
    }
}
```

`main` is Java's program entry point. `static` lets it run without an object;
an ordinary problem-solving method is called through an object such as
`solution`.

## Java problem

- Number: 709
- Title: To Lower Case
- Link: https://leetcode.com/problems/to-lower-case/
- Difficulty: Easy
- Language: Java
- Attempt type: guided review

### Main idea

The task is exactly what `String.toLowerCase()` already does. Calling it turns
uppercase English letters into lowercase letters and keeps other characters,
such as `-` and `7`, unchanged.

Example: `"Java-709!"` becomes `"java-709!"`.

### Final core code

```java
public String toLowerCase(String s) {
    return s.toLowerCase();
}
```

### Complexity

- Time: O(n), because Java examines the characters in the string.
- Space: O(n), because the result is a new string.

### Mistakes to avoid

- Write strings with double quotes (`"Hello"`), not single quotes.
- Remember that `toLowerCase()` returns a new string; it does not modify the
  old one.
- Do not manually write a loop when a clear built-in method exactly matches
  the requirement.

## SQL problem

- Number: 1667
- Title: Fix Names in a Table
- Link: https://leetcode.com/problems/fix-names-in-a-table/
- Difficulty: Easy
- Language: SQL (MySQL)
- Attempt type: guided practice

### Main idea

Split every name into two pieces: its first letter and the remaining letters.
Make the first piece uppercase, make the second piece lowercase, then join
them with `CONCAT`.

For example, `aLice` becomes `Alice`:

```text
LEFT(name, 1)       -> a -> UPPER(...) -> A
SUBSTRING(name, 2)  -> Lice -> LOWER(...) -> lice
CONCAT(...)         -> Alice
```

### Final query

```sql
SELECT
    user_id,
    CONCAT(UPPER(LEFT(name, 1)), LOWER(SUBSTRING(name, 2))) AS name
FROM Users
ORDER BY user_id;
```

### SQL concept

This practices SQL string functions: `LEFT`, `SUBSTRING`, `UPPER`, `LOWER`,
and `CONCAT`. `ORDER BY user_id` makes the output order match the requirement.

### Mistakes to avoid

- `LEFT(name, 1)` retrieves one character; `LEFT(name, 0)` retrieves none.
- Transform both parts: uppercasing only the first letter does not correct the
  remaining mixed-case letters.
- Do not omit `ORDER BY user_id` when the problem explicitly requires order.
