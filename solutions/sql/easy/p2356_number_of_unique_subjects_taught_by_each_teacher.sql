-- LeetCode 2356: Number of Unique Subjects Taught by Each Teacher
-- Problem: https://leetcode.com/problems/number-of-unique-subjects-taught-by-each-teacher/
--
-- Table: Teacher
--
-- +-------------+------+
-- | Column Name | Type |
-- +-------------+------+
-- | teacher_id  | int  |
-- | subject_id  | int  |
-- | dept_id     | int  |
-- +-------------+------+
-- (subject_id, dept_id) is the primary key for this table.
--
-- Goal:
-- Calculate the number of unique subjects each teacher teaches in the university.
--
-- Concept:
-- GROUP BY teacher_id puts all rows for the same teacher into one group.
-- COUNT(DISTINCT subject_id) counts each subject only once per teacher, even if
-- the teacher teaches the same subject in multiple departments.

SELECT
    teacher_id,
    -- 同一個老師可能在不同系所（dept_id）教同一門課（subject_id），
    -- 所以要加上 DISTINCT，避免重複計算相同的 subject_id。
    COUNT(DISTINCT subject_id) AS cnt
FROM Teacher
-- 依照老師分組，讓每一位老師最後只輸出一列統計結果。
GROUP BY teacher_id;
