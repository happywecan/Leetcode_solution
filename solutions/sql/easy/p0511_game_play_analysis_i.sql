-- LeetCode 511: Game Play Analysis I
-- Problem: https://leetcode.com/problems/game-play-analysis-i/
--
-- Table: Activity
--
-- +--------------+---------+
-- | Column Name  | Type    |
-- +--------------+---------+
-- | player_id    | int     |
-- | device_id    | int     |
-- | event_date   | date    |
-- | games_played | int     |
-- +--------------+---------+
--
-- Goal:
-- Return the first login date for each player.
--
-- Concept:
-- GROUP BY creates one group per player. MIN returns the earliest event_date
-- in each player's group.

SELECT
    player_id,
    MIN(event_date) AS first_login
FROM Activity
GROUP BY player_id;
