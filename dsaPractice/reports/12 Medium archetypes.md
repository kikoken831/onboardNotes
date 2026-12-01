# 12 Medium Archetypes — Gateway Problems

Work through these in phase order. 5-8 problems per archetype.

## Phase 1: Hard Easys (minimal leap from templates)

| Archetype | Gateway Problem | LC# | Slug | Conceptual Leap |
|---|---|---|---|---|
| Two Pointers | Container With Most Water | 11 | `container-with-most-water` | Fix one pointer, move the other based on a condition |
| Sliding Window + HashMap | Longest Substring Without Repeating Chars | 3 | `longest-substring-without-repeating-characters` | Variable-size window with running state in a hash map |
| Interval Merging | Merge Intervals | 56 | `merge-intervals` | Sort by start, then sweep and merge overlapping |

## Phase 2: True Mediums (one significant conceptual leap)

| Archetype | Gateway Problem | LC# | Slug | Conceptual Leap |
|---|---|---|---|---|
| Binary Search on Answer | Koko Eating Bananas | 875 | *not in catalogue* | "Search the answer, not the array" — binary search over the result space |
| Tree Paths | Diameter of Binary Tree | 543 | `diameter-of-binary-tree` | Return one value to parent, update global with another |
| Backtracking + Pruning | Subsets | 78 | `subsets` | Choose / recurse / un-choose, with branch pruning |
| Heap / PQ | K Closest Points to Origin | 973 | `k-closest-points-to-origin` | Heap gives you the best available choice at each step |
| DP (1D) | House Robber | 198 | `house-robber` | Cached recursion, not a mysterious table |
| DP (2D) | Unique Paths | 62 | `unique-paths` | Two-dimensional state definition |

## Phase 3: Easy Hards (multiple leaps or combining patterns)

| Archetype | Gateway Problem | LC# | Slug | Conceptual Leap |
|---|---|---|---|---|
| Graph BFS with State | Number of Islands | 200 | `number-of-islands` | BFS/DFS on implicit graph with expanded state |
| Monotonic Stack | Daily Temperatures | 739 | *not in catalogue* | Push indices, pop on condition, sentinel flush |
| Topological Sort | Course Schedule | 207 | `course-schedule` | In-degree count as cycle check; Kahn's algorithm |
| Trie | Implement Trie | 208 | `implement-trie-prefix-tree` | 26-child nodes, isWord flag, prefix queries |

## How to open these

```bash
./judge open merge-intervals        # creates solutions/<slug>/Solution.java
./judge show merge-intervals        # full statement (--hints for hints)
./judge run  merge-intervals        # compile, test, grade
```

## Substitutes for missing problems

- **Koko Eating Bananas (875):** Use `p-bs-on-answer` drill as template base, then practice on `find-peak-element` or `find-minimum-in-rotated-sorted-array` from T3
- **Daily Temperatures (739):** Use `p-mono-next-greater`, `p-mono-prev-smaller`, `p-mono-sentinel` drills as template base
