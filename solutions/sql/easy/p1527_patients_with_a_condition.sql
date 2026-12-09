-- LeetCode 1527: Patients With a Condition
-- Problem: https://leetcode.com/problems/patients-with-a-condition/
--
-- Table: Patients
--
-- +--------------+---------+
-- | Column Name  | Type    |
-- +--------------+---------+
-- | patient_id   | int     |
-- | patient_name | varchar |
-- | conditions   | varchar |
-- +--------------+---------+
--
-- Goal:
-- Return patients whose conditions include a type I diabetes code. Such a code
-- begins with DIAB1 and appears either at the start of conditions or after a space.
--
-- Concept:
-- LIKE checks a text pattern. The % wildcard means "zero or more characters".
-- Check both possible code positions so DIAB1 is matched as a complete code prefix.

SELECT patient_id, patient_name, conditions
FROM Patients
WHERE conditions LIKE 'DIAB1%'
   OR conditions LIKE '% DIAB1%';
