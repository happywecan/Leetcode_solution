-- LeetCode 1378: Replace Employee ID With The Unique Identifier
-- Problem: https://leetcode.com/problems/replace-employee-id-with-the-unique-identifier/
--
-- Table: Employees
--
-- +---------------+---------+
-- | Column Name   | Type    |
-- +---------------+---------+
-- | id            | int     |
-- | name          | varchar |
-- +---------------+---------+
-- id is the primary key for this table.
--
-- Table: EmployeeUNI
--
-- +---------------+---------+
-- | Column Name   | Type    |
-- +---------------+---------+
-- | id            | int     |
-- | unique_id     | int     |
-- +---------------+---------+
-- (id, unique_id) is the primary key for this table.
--
-- Goal:
-- Show the unique_id of each employee. If an employee does not have a unique_id,
-- show NULL instead.
--
-- Concept:
-- LEFT JOIN keeps every row from the left table (Employees), even when there is
-- no matching id in EmployeeUNI. Unmatched rows automatically get NULL for
-- unique_id.

SELECT 
    eu.unique_id,
    e.name
FROM Employees AS e
LEFT JOIN EmployeeUNI AS eu
ON e.id = eu.id;

SELECT
    eu.unique_id,
    e.name
-- Employees 放左邊當作主表，確保每位員工都一定會出現在結果裡。
FROM Employees AS e
-- 用 LEFT JOIN 對應 EmployeeUNI；如果某位員工在右表找不到編號，unique_id 會自動補成 NULL。
LEFT JOIN EmployeeUNI AS eu
    ON e.id = eu.id;
