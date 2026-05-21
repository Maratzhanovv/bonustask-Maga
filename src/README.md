# Bonus Task - Dijkstra Algorithm

This project implements Dijkstra’s Algorithm for finding the shortest path in a weighted graph.

## What was added

- Added weighted edges
- Created Edge class with weight field
- Implemented dijkstra(int start)
- Used adjacency list for graph storage

## How it works

Dijkstra’s Algorithm finds the shortest distance from the starting vertex to all other vertices in the graph.

## Example

```java
g.dijkstra(0);
```

## Example Output

```text
Dijkstra result from vertex 0:
To 0 = 0
To 1 = 4
To 2 = 2
To 3 = 9
To 4 = 5
```

## Files

- Edge.java
- Graph.java
- Main.java