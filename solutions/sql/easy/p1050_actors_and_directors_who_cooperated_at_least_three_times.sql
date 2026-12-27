-- LeetCode 1050: Actors and Directors Who Cooperated At Least Three Times
-- Problem: https://leetcode.com/problems/actors-and-directors-who-cooperated-at-least-three-times/
--
-- Table: ActorDirector
--
-- +-------------+---------+
-- | Column Name | Type    |
-- +-------------+---------+
-- | actor_id    | int     |
-- | director_id | int     |
-- | timestamp   | int     |
-- +-------------+---------+
-- timestamp is the primary key for this table.
--
-- Goal:
-- Find all (actor_id, director_id) pairs where the actor has cooperated with
-- the director at least three times.
--
-- Concept:
-- GROUP BY actor_id, director_id groups rows by each unique actor-director pair.
-- HAVING COUNT(*) >= 3 filters groups after aggregation, keeping only pairs
-- that appear at least 3 times.

SELECT
    actor_id,
    director_id
FROM ActorDirector
-- 同時用 actor_id 和 director_id 分組，把「同一位演員＋同一位導演」的合作紀錄放進同一組。
GROUP BY actor_id, director_id
-- 分組完成後再用 HAVING 篩選「合作次數至少 3 次」的組合（WHERE 不能直接放 COUNT(*)）。
HAVING COUNT(*) >= 3;
