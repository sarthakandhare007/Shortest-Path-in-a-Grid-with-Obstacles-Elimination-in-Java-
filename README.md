# Shortest-Path-in-a-Grid-with-Obstacles-Elimination-in-Java-
Problem

You are given an m x n grid where:

0 = empty cell

1 = obstacle


You can move up, down, left, right.
You are allowed to eliminate at most k obstacles.

Return the shortest path length from (0,0) to (m-1,n-1) or -1 if impossible.


---

Example

Input:
grid = [
  [0,0,0],
  [1,1,0],
  [0,0,0],
  [0,1,1],
  [0,0,0]
], k = 1

Output: 6

Path: (0,0) → (0,1) → (0,2) → (1,2) → (2,2) → (3,2) → (4,2)


---

🔹 Intuition

This is shortest path in a grid with extra state (remaining eliminations).

We use BFS:

State = (x, y, remaining_k).

If we step into an obstacle, reduce k.

Use a visited[x][y][remaining_k] to avoid revisits with same or worse state.

