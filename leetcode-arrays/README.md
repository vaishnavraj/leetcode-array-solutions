# LeetCode Array Problems — Complete Java Solutions

> **150+ problems** organized by pattern/technique. Each solution includes:
> - LeetCode number & difficulty
> - Problem description (one-liner)
> - Optimal Java solution
> - Time & Space complexity

---

## File Index

| # | File | Pattern | Problems |
|---|------|---------|----------|
| 01 | `A01_TwoPointers.java` | **Two Pointers** | Two Sum, 3Sum, 4Sum, Remove Duplicates, Move Zeroes, Sort Colors, Container With Most Water, Trapping Rain Water, Squares Sorted Array, Next Permutation, Boats to Save People, Backspace Compare |
| 02 | `A02_SlidingWindow.java` | **Sliding Window** | Best Time to Buy Stock, Max Subarray, Min Size Subarray Sum, Longest Substring Without Repeating, Fruit Into Baskets, Character Replacement, Max Consecutive Ones III, Subarray Product < K, Sliding Window Max, Min Window Substring, Find Anagrams, Permutation in String, Grumpy Owner, Nice Subarrays, K Different Integers |
| 03 | `A03_BinarySearch.java` | **Binary Search** | Binary Search, Search Insert, First/Last Position, Rotated Array I/II, Find Min Rotated I/II, Peak Element, Find Duplicate, Kth Smallest Matrix, Median Two Arrays, Split Array Largest Sum, Ship Packages, Koko Bananas, Single Element Sorted, Search 2D Matrix I/II |
| 04 | `A04_PrefixSum.java` | **Prefix Sum** | Running Sum, Range Sum Query 1D/2D, Subarray Sum = K, Continuous Subarray Sum, Subarrays Divisible by K, Product Except Self, Pivot Index, Contiguous Array, Max Subarray Len = K, Odd Sum Subarrays, Make Sum Divisible by P |
| 05 | `A05_HashMap.java` | **HashMap / Set / Bit** | Contains Duplicate I/II, Longest Consecutive, Group Anagrams, Top K Frequent, Valid Sudoku, Encode/Decode Strings, First Missing Positive, Majority Element I/II, Intersection I/II, Disappeared Numbers, Find Duplicates, Single Number I/II/III, Missing Number |
| 06 | `A06_Sorting.java` | **Sorting** | Merge Sorted Array, Merge Sort, Kth Largest (Quickselect), Largest Number, Maximum Gap, H-Index, Wiggle Sort II, Frequency Sort, Relative Sort, Count Smaller After Self |
| 07 | `A07_Matrix.java` | **Matrix** | Set Matrix Zeroes, Spiral Matrix I/II, Rotate Image, Transpose, Diagonal Traverse, Reshape, Game of Life, Word Search, Number of Islands, Max Area Island, Surrounded Regions, Maximal Square, Maximal Rectangle |
| 08 | `A08_Intervals.java` | **Intervals** | Merge Intervals, Insert Interval, Non-overlapping, Meeting Rooms I/II, Min Arrows Balloons, Interval Intersections, Remove Covered, Car Pooling, My Calendar |
| 09 | `A09_StackBased.java` | **Stack-based** | Largest Rectangle Histogram, Daily Temperatures, Next Greater Element I/II, Trapping Rain Water (stack), Min Stack, Asteroid Collision, Stock Span, Sum Subarray Mins, Subarray Ranges, Remove K Digits |
| 10 | `A10_Greedy.java` | **Greedy** | Stock II, Jump Game I/II, Gas Station, Candy, Task Scheduler, Queue Reconstruction, Assign Cookies, Max Units Truck, Min Platforms, Min Increment Unique, Reduce Array Size |
| 11 | `A11_DynamicProgramming.java` | **Dynamic Programming** | Climbing Stairs, House Robber I/II, Max Product Subarray, Coin Change I/II, LIS, Number of LIS, Partition Equal Subset, Target Sum, Stock III/IV/Cooldown/Fee, Min Path Sum, Unique Paths I/II, Word Break, Decode Ways, Combination Sum IV |
| 12 | `A12_Miscellaneous.java` | **Misc / Math / Simulation** | Pascal's Triangle I/II, Rotate Array, Shuffle Array, Plus One, Monotonic Array, Check Double, Third Max, Array Partition, Find Duplicate, Max Points Cards, Richest Customer, Kids Candies, Good Pairs, Shuffle Array, Build from Permutation, Concatenation, Place Flowers, Balloons, Design HashMap, Count Primes |

---

## Problem Count by Difficulty

| Difficulty | Count |
|-----------|-------|
| Easy      | ~50   |
| Medium    | ~85   |
| Hard      | ~15   |
| **Total** | **~150** |

---

## How to Use

1. **By Pattern** — Pick the file matching the technique you want to practice.
2. **By Problem** — Search for the LC number (e.g., `LC #42`).
3. **Study Order** — Start with Two Pointers → Sliding Window → Binary Search → Prefix Sum → HashMap → Sorting → Matrix → Intervals → Stack → Greedy → DP → Misc.

---

## Complexity Quick Reference

| Pattern | Typical Time | Typical Space |
|---------|-------------|---------------|
| Two Pointers | O(n) or O(n²) | O(1) |
| Sliding Window | O(n) | O(1) or O(k) |
| Binary Search | O(log n) | O(1) |
| Prefix Sum | O(n) | O(n) |
| HashMap/Set | O(n) | O(n) |
| Sorting | O(n log n) | O(1)–O(n) |
| Matrix | O(m×n) | O(1)–O(m×n) |
| Intervals | O(n log n) | O(n) |
| Stack | O(n) | O(n) |
| Greedy | O(n) or O(n log n) | O(1)–O(n) |
| DP | O(n) to O(n²) | O(n) |
