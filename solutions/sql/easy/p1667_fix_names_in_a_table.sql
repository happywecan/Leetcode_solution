-- LeetCode 1667: Fix Names in a Table
-- Problem: https://leetcode.com/problems/fix-names-in-a-table/
--
-- Table: Users
--
-- +-------------+---------+
-- | Column Name | Type    |
-- +-------------+---------+
-- | user_id     | int     |
-- | name        | varchar |
-- +-------------+---------+
--
-- Goal:
-- Show every user_id and name. Each name must have its first letter uppercase
-- and all remaining letters lowercase. Sort the result by user_id.
--
-- Concept:
-- LEFT(name, 1) takes the first character. SUBSTRING(name, 2) takes the rest.
-- Then UPPER and LOWER normalize the two parts, and CONCAT joins them again.

SELECT
    user_id,
    CONCAT(UPPER(LEFT(name, 1)), LOWER(SUBSTRING(name, 2))) AS name
FROM Users
ORDER BY user_id;
