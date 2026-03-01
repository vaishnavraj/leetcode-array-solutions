package leetcodearrays;

import java.util.*;

/**
 * ========================================================================
 *  LEETCODE ARRAY PROBLEMS — PATTERN 10: GREEDY
 * ========================================================================
 */
public class A10_Greedy {

    // ────────────────────────────────────────────────────────────────
    // 1. Best Time to Buy and Sell Stock II (LC #122) | Medium
    // You can do as many transactions as you want.
    // ────────────────────────────────────────────────────────────────
    public int maxProfitII(int[] prices) {
        int profit = 0;
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] > prices[i - 1]) {
                profit += prices[i] - prices[i - 1];
            }
        }
        return profit;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 2. Jump Game (LC #55) | Medium
    // Can you reach the last index?
    // ────────────────────────────────────────────────────────────────
    public boolean canJump(int[] nums) {
        int maxReach = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i > maxReach) return false;
            maxReach = Math.max(maxReach, i + nums[i]);
        }
        return true;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 3. Jump Game II (LC #45) | Medium
    // Minimum jumps to reach last index.
    // ────────────────────────────────────────────────────────────────
    public int jump(int[] nums) {
        int jumps = 0, currentEnd = 0, farthest = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            farthest = Math.max(farthest, i + nums[i]);
            if (i == currentEnd) {
                jumps++;
                currentEnd = farthest;
            }
        }
        return jumps;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 4. Gas Station (LC #134) | Medium
    // Find starting gas station index for a circular tour.
    // ────────────────────────────────────────────────────────────────
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int totalSurplus = 0, currentSurplus = 0, start = 0;
        for (int i = 0; i < gas.length; i++) {
            int diff = gas[i] - cost[i];
            totalSurplus += diff;
            currentSurplus += diff;
            if (currentSurplus < 0) {
                start = i + 1;
                currentSurplus = 0;
            }
        }
        return totalSurplus >= 0 ? start : -1;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 5. Candy (LC #135) | Hard
    // Give minimum candies to children based on ratings.
    // ────────────────────────────────────────────────────────────────
    public int candy(int[] ratings) {
        int n = ratings.length;
        int[] candies = new int[n];
        Arrays.fill(candies, 1);
        // Left to right
        for (int i = 1; i < n; i++) {
            if (ratings[i] > ratings[i - 1]) candies[i] = candies[i - 1] + 1;
        }
        // Right to left
        for (int i = n - 2; i >= 0; i--) {
            if (ratings[i] > ratings[i + 1]) candies[i] = Math.max(candies[i], candies[i + 1] + 1);
        }
        int total = 0;
        for (int c : candies) total += c;
        return total;
    }
    // Time: O(n) | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 6. Task Scheduler (LC #621) | Medium
    // Find least intervals to finish all tasks with cooldown n.
    // ────────────────────────────────────────────────────────────────
    public int leastInterval(char[] tasks, int n) {
        int[] count = new int[26];
        for (char t : tasks) count[t - 'A']++;
        int maxFreq = 0, maxCount = 0;
        for (int c : count) maxFreq = Math.max(maxFreq, c);
        for (int c : count) if (c == maxFreq) maxCount++;
        int intervals = (maxFreq - 1) * (n + 1) + maxCount;
        return Math.max(intervals, tasks.length);
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 7. Queue Reconstruction by Height (LC #406) | Medium
    // Reconstruct queue based on [height, count of taller people in front].
    // ────────────────────────────────────────────────────────────────
    public int[][] reconstructQueue(int[][] people) {
        // Sort: descending height, ascending k
        Arrays.sort(people, (a, b) -> a[0] != b[0] ? b[0] - a[0] : a[1] - b[1]);
        List<int[]> result = new ArrayList<>();
        for (int[] p : people) result.add(p[1], p);
        return result.toArray(new int[people.length][]);
    }
    // Time: O(n²) | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 8. Assign Cookies (LC #455) | Easy
    // Assign cookies to children to maximize content children.
    // ────────────────────────────────────────────────────────────────
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int child = 0, cookie = 0;
        while (child < g.length && cookie < s.length) {
            if (s[cookie] >= g[child]) child++;
            cookie++;
        }
        return child;
    }
    // Time: O(n log n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 9. Maximum Units on a Truck (LC #1710) | Easy
    // Max total number of units that can be put on the truck.
    // ────────────────────────────────────────────────────────────────
    public int maximumUnits(int[][] boxTypes, int truckSize) {
        Arrays.sort(boxTypes, (a, b) -> b[1] - a[1]);
        int units = 0;
        for (int[] box : boxTypes) {
            int take = Math.min(box[0], truckSize);
            units += take * box[1];
            truckSize -= take;
            if (truckSize == 0) break;
        }
        return units;
    }
    // Time: O(n log n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 10. Minimum Number of Platforms (Classic) | Medium
    // Min platforms needed for given arrival/departure times.
    // ────────────────────────────────────────────────────────────────
    public int findPlatform(int[] arr, int[] dep) {
        Arrays.sort(arr);
        Arrays.sort(dep);
        int platforms = 0, maxPlatforms = 0;
        int i = 0, j = 0;
        while (i < arr.length) {
            if (arr[i] <= dep[j]) {
                platforms++;
                i++;
            } else {
                platforms--;
                j++;
            }
            maxPlatforms = Math.max(maxPlatforms, platforms);
        }
        return maxPlatforms;
    }
    // Time: O(n log n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 11. Minimum Increment to Make Array Unique (LC #945) | Medium
    // Min increments to make all values unique.
    // ────────────────────────────────────────────────────────────────
    public int minIncrementForUnique(int[] nums) {
        Arrays.sort(nums);
        int moves = 0;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] <= nums[i - 1]) {
                int needed = nums[i - 1] + 1;
                moves += needed - nums[i];
                nums[i] = needed;
            }
        }
        return moves;
    }
    // Time: O(n log n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 12. Reduce Array Size to The Half (LC #1338) | Medium
    // Choose minimum set of integers to remove at least half of elements.
    // ────────────────────────────────────────────────────────────────
    public int minSetSize(int[] arr) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int a : arr) count.merge(a, 1, Integer::sum);
        Integer[] freqs = count.values().toArray(new Integer[0]);
        Arrays.sort(freqs, Collections.reverseOrder());
        int removed = 0, steps = 0;
        for (int f : freqs) {
            removed += f;
            steps++;
            if (removed >= arr.length / 2) break;
        }
        return steps;
    }
    // Time: O(n log n) | Space: O(n)
}
