package leetcodearrays;

import java.util.*;

/**
 * ========================================================================
 *  LEETCODE ARRAY PROBLEMS — PATTERN 8: INTERVALS
 * ========================================================================
 */
public class A08_Intervals {

    // ────────────────────────────────────────────────────────────────
    // 1. Merge Intervals (LC #56) | Medium
    // Merge overlapping intervals.
    // ────────────────────────────────────────────────────────────────
    public int[][] mergeIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        List<int[]> merged = new ArrayList<>();
        for (int[] interval : intervals) {
            if (merged.isEmpty() || merged.get(merged.size() - 1)[1] < interval[0]) {
                merged.add(interval);
            } else {
                merged.get(merged.size() - 1)[1] =
                        Math.max(merged.get(merged.size() - 1)[1], interval[1]);
            }
        }
        return merged.toArray(new int[merged.size()][]);
    }
    // Time: O(n log n) | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 2. Insert Interval (LC #57) | Medium
    // Insert new interval and merge if necessary.
    // ────────────────────────────────────────────────────────────────
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> result = new ArrayList<>();
        int i = 0, n = intervals.length;
        // Add all intervals before newInterval
        while (i < n && intervals[i][1] < newInterval[0]) {
            result.add(intervals[i++]);
        }
        // Merge overlapping intervals
        while (i < n && intervals[i][0] <= newInterval[1]) {
            newInterval[0] = Math.min(newInterval[0], intervals[i][0]);
            newInterval[1] = Math.max(newInterval[1], intervals[i][1]);
            i++;
        }
        result.add(newInterval);
        // Add remaining
        while (i < n) result.add(intervals[i++]);
        return result.toArray(new int[result.size()][]);
    }
    // Time: O(n) | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 3. Non-overlapping Intervals (LC #435) | Medium
    // Remove minimum number of intervals to make rest non-overlapping.
    // ────────────────────────────────────────────────────────────────
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[1] - b[1]);
        int count = 0, prevEnd = Integer.MIN_VALUE;
        for (int[] interval : intervals) {
            if (interval[0] >= prevEnd) {
                prevEnd = interval[1];
            } else {
                count++;
            }
        }
        return count;
    }
    // Time: O(n log n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 4. Meeting Rooms (LC #252) | Easy (Premium)
    // Check if a person can attend all meetings.
    // ────────────────────────────────────────────────────────────────
    public boolean canAttendMeetings(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] < intervals[i - 1][1]) return false;
        }
        return true;
    }
    // Time: O(n log n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 5. Meeting Rooms II (LC #253) | Medium (Premium)
    // Find minimum number of conference rooms required.
    // ────────────────────────────────────────────────────────────────
    public int minMeetingRooms(int[][] intervals) {
        int[] starts = new int[intervals.length];
        int[] ends = new int[intervals.length];
        for (int i = 0; i < intervals.length; i++) {
            starts[i] = intervals[i][0];
            ends[i] = intervals[i][1];
        }
        Arrays.sort(starts);
        Arrays.sort(ends);
        int rooms = 0, endPtr = 0;
        for (int i = 0; i < starts.length; i++) {
            if (starts[i] < ends[endPtr]) rooms++;
            else endPtr++;
        }
        return rooms;
    }
    // Time: O(n log n) | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 6. Minimum Number of Arrows to Burst Balloons (LC #452) | Medium
    // Min arrows to burst all balloons.
    // ────────────────────────────────────────────────────────────────
    public int findMinArrowShots(int[][] points) {
        Arrays.sort(points, (a, b) -> Integer.compare(a[1], b[1]));
        int arrows = 1;
        int end = points[0][1];
        for (int i = 1; i < points.length; i++) {
            if (points[i][0] > end) {
                arrows++;
                end = points[i][1];
            }
        }
        return arrows;
    }
    // Time: O(n log n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 7. Interval List Intersections (LC #986) | Medium
    // Find intersection of two sorted interval lists.
    // ────────────────────────────────────────────────────────────────
    public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {
        List<int[]> result = new ArrayList<>();
        int i = 0, j = 0;
        while (i < firstList.length && j < secondList.length) {
            int lo = Math.max(firstList[i][0], secondList[j][0]);
            int hi = Math.min(firstList[i][1], secondList[j][1]);
            if (lo <= hi) result.add(new int[]{lo, hi});
            if (firstList[i][1] < secondList[j][1]) i++;
            else j++;
        }
        return result.toArray(new int[result.size()][]);
    }
    // Time: O(m + n) | Space: O(m + n)


    // ────────────────────────────────────────────────────────────────
    // 8. Remove Covered Intervals (LC #1288) | Medium
    // Remove intervals covered by another. Return remaining count.
    // ────────────────────────────────────────────────────────────────
    public int removeCoveredIntervals(int[][] intervals) {
        // Sort by start ascending, then by end descending
        Arrays.sort(intervals, (a, b) -> a[0] != b[0] ? a[0] - b[0] : b[1] - a[1]);
        int count = 0, prevEnd = 0;
        for (int[] interval : intervals) {
            if (interval[1] > prevEnd) {
                count++;
                prevEnd = interval[1];
            }
        }
        return count;
    }
    // Time: O(n log n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 9. Car Pooling (LC #1094) | Medium
    // Check if it's possible to pick up and drop off all passengers.
    // ────────────────────────────────────────────────────────────────
    public boolean carPooling(int[][] trips, int capacity) {
        int[] diff = new int[1001]; // max location
        for (int[] trip : trips) {
            diff[trip[1]] += trip[0];
            diff[trip[2]] -= trip[0];
        }
        int current = 0;
        for (int d : diff) {
            current += d;
            if (current > capacity) return false;
        }
        return true;
    }
    // Time: O(n + 1001) | Space: O(1001)


    // ────────────────────────────────────────────────────────────────
    // 10. My Calendar I (LC #729) | Medium
    // Implement a calendar that doesn't allow double booking.
    // ────────────────────────────────────────────────────────────────
    static class MyCalendar {
        TreeMap<Integer, Integer> calendar;

        public MyCalendar() {
            calendar = new TreeMap<>();
        }

        public boolean book(int start, int end) {
            Map.Entry<Integer, Integer> prev = calendar.floorEntry(start);
            Map.Entry<Integer, Integer> next = calendar.ceilingEntry(start);
            if (prev != null && prev.getValue() > start) return false;
            if (next != null && next.getKey() < end) return false;
            calendar.put(start, end);
            return true;
        }
    }
    // Time: O(log n) per booking | Space: O(n)
}
