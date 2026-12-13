-- Week 1: SQL JOINs
-- Tables:
--   users(id, name): 1 Anna, 2 Marco, 3 Luca, 4 Sara
--   tasks(id, title, status, user_id):
--     1 Fix login bug (DONE, 1), 2 Write README (TODO, 1), 3 Add tests (TODO, 2),
--     4 Update docs (TODO, NULL), 5 Deploy app (DONE, 4)

-- 1. Name and title of TODO tasks that have a user.
SELECT users.name, tasks.title
FROM users
INNER JOIN tasks ON users.id = tasks.user_id
WHERE tasks.status = 'TODO';
-- Expected:
-- Anna  | Write README
-- Marco | Add tests

-- 2. All users with their tasks, including users without tasks, ordered by name and title.
SELECT users.name, tasks.title
FROM users
LEFT JOIN tasks ON users.id = tasks.user_id
ORDER BY users.name ASC, tasks.title ASC;
-- Expected:
-- Anna  | Fix login bug
-- Anna  | Write README
-- Luca  | NULL
-- Marco | Add tests
-- Sara  | Deploy app

-- 3. Names of users without any task.
-- LEFT JOIN keeps all users; users without tasks have NULL in tasks columns.
SELECT users.name
FROM users
LEFT JOIN tasks ON users.id = tasks.user_id
WHERE tasks.id IS NULL;
-- Expected:
-- Luca


1. Il totale delle ore e la media delle ore di tutti i task (una riga sola).
SELECT SUM(H)