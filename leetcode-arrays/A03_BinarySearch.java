package leetcodearrays;

import java.util.*;

/**
 * ========================================================================
 *  LEETCODE ARRAY PROBLEMS — PATTERN 3: BINARY SEARCH
 * ========================================================================
 */
public class A03_BinarySearch {

    // ────────────────────────────────────────────────────────────────
    // 1. Binary Search (LC #704) | Easy
    // Standard binary search on sorted array.
    // ────────────────────────────────────────────────────────────────
    public int search(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) return mid;
            else if (nums[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }
    // Time: O(log n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 2. Search Insert Position (LC #35) | Easy
    // Find index where target would be inserted in sorted array.
    // ────────────────────────────────────────────────────────────────
    public int searchInsert(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) return mid;
            else if (nums[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return left;
    }
    // Time: O(log n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 3. Find First and Last Position of Element (LC #34) | Medium
    // Find the starting and ending position of a target in sorted array.
    // ────────────────────────────────────────────────────────────────
    public int[] searchRange(int[] nums, int target) {
        return new int[]{findBound(nums, target, true), findBound(nums, target, false)};
    }
    private int findBound(int[] nums, int target, boolean isFirst) {
        int left = 0, right = nums.length - 1, result = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                result = mid;
                if (isFirst) right = mid - 1;
                else left = mid + 1;
            } else if (nums[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return result;
    }
    // Time: O(log n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 4. Search in Rotated Sorted Array (LC #33) | Medium
    // Search target in a rotated sorted array (no duplicates).
    // ────────────────────────────────────────────────────────────────
    public int searchRotated(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) return mid;
            // Left half is sorted
            if (nums[left] <= nums[mid]) {
                if (target >= nums[left] && target < nums[mid]) right = mid - 1;
                else left = mid + 1;
            }
            // Right half is sorted
            else {
                if (target > nums[mid] && target <= nums[right]) left = mid + 1;
                else right = mid - 1;
            }
        }
        return -1;
    }
    // Time: O(log n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 5. Search in Rotated Sorted Array II (LC #81) | Medium
    // Same as above but with duplicates. Returns boolean.
    // ────────────────────────────────────────────────────────────────
    public boolean searchRotatedII(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) return true;
            // Handle duplicates
            if (nums[left] == nums[mid] && nums[mid] == nums[right]) {
                left++;
                right--;
            } else if (nums[left] <= nums[mid]) {
                if (target >= nums[left] && target < nums[mid]) right = mid - 1;
                else left = mid + 1;
            } else {
                if (target > nums[mid] && target <= nums[right]) left = mid + 1;
                else right = mid - 1;
            }
        }
        return false;
    }
    // Time: O(log n) avg, O(n) worst | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 6. Find Minimum in Rotated Sorted Array (LC #153) | Medium
    // ────────────────────────────────────────────────────────────────
    public int findMin(int[] nums) {
        int left = 0, right = nums.length - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] > nums[right]) left = mid + 1;
            else right = mid;
        }
        return nums[left];
    }
    // Time: O(log n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 7. Find Minimum in Rotated Sorted Array II (LC #154) | Hard
    // Same as above but with duplicates.
    // ────────────────────────────────────────────────────────────────
    public int findMinII(int[] nums) {
        int left = 0, right = nums.length - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] > nums[right]) left = mid + 1;
            else if (nums[mid] < nums[right]) right = mid;
            else right--;
        }
        return nums[left];
    }
    // Time: O(log n) avg, O(n) worst | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 8. Peak Element (LC #162) | Medium
    // Find a peak element (greater than its neighbors).
    // ────────────────────────────────────────────────────────────────
    public int findPeakElement(int[] nums) {
        int left = 0, right = nums.length - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] > nums[mid + 1]) right = mid;
            else left = mid + 1;
        }
        return left;
    }
    // Time: O(log n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 9. Find the Duplicate Number (LC #287) | Medium
    // Array of n+1 integers in [1, n]. Find the duplicate (Floyd's).
    // ────────────────────────────────────────────────────────────────
    public int findDuplicate(int[] nums) {
        int slow = nums[0], fast = nums[0];
        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while (slow != fast);
        slow = nums[0];
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }
        return slow;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 10. Kth Smallest Element in a Sorted Matrix (LC #378) | Medium
    // n x n matrix where rows and columns are sorted.
    // ────────────────────────────────────────────────────────────────
    public int kthSmallest(int[][] matrix, int k) {
        int n = matrix.length;
        int low = matrix[0][0], high = matrix[n - 1][n - 1];
        while (low < high) {
            int mid = low + (high - low) / 2;
            int count = countLessOrEqual(matrix, mid, n);
            if (count < k) low = mid + 1;
            else high = mid;
        }
        return low;
    }
    private int countLessOrEqual(int[][] matrix, int target, int n) {
        int count = 0, row = n - 1, col = 0;
        while (row >= 0 && col < n) {
            if (matrix[row][col] <= target) {
                count += row + 1;
                col++;
            } else {
                row--;
            }
        }
        return count;
    }
    // Time: O(n * log(max-min)) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 11. Median of Two Sorted Arrays (LC #4) | Hard
    // Find median of two sorted arrays in O(log(min(m,n))).
    // ────────────────────────────────────────────────────────────────
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if (nums1.length > nums2.length) return findMedianSortedArrays(nums2, nums1);
        int m = nums1.length, n = nums2.length;
        int low = 0, high = m;
        while (low <= high) {
            int partX = (low + high) / 2;
            int partY = (m + n + 1) / 2 - partX;
            int maxLeftX = (partX == 0) ? Integer.MIN_VALUE : nums1[partX - 1];
            int minRightX = (partX == m) ? Integer.MAX_VALUE : nums1[partX];
            int maxLeftY = (partY == 0) ? Integer.MIN_VALUE : nums2[partY - 1];
            int minRightY = (partY == n) ? Integer.MAX_VALUE : nums2[partY];
            if (maxLeftX <= minRightY && maxLeftY <= minRightX) {
                if ((m + n) % 2 == 0) {
                    return (Math.max(maxLeftX, maxLeftY) + Math.min(minRightX, minRightY)) / 2.0;
                } else {
                    return Math.max(maxLeftX, maxLeftY);
                }
            } else if (maxLeftX > minRightY) {
                high = partX - 1;
            } else {
                low = partX + 1;
            }
        }
        throw new IllegalArgumentException("Input arrays are not sorted");
    }
    // Time: O(log(min(m,n))) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 12. Split Array Largest Sum (LC #410) | Hard
    // Split array into k subarrays to minimize the largest sum.
    // ────────────────────────────────────────────────────────────────
    public int splitArray(int[] nums, int k) {
        int low = 0, high = 0;
        for (int num : nums) {
            low = Math.max(low, num);
            high += num;
        }
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (canSplit(nums, k, mid)) high = mid;
            else low = mid + 1;
        }
        return low;
    }
    private boolean canSplit(int[] nums, int k, int maxSum) {
        int count = 1, currentSum = 0;
        for (int num : nums) {
            currentSum += num;
            if (currentSum > maxSum) {
                count++;
                currentSum = num;
            }
        }
        return count <= k;
    }
    // Time: O(n * log(sum)) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 13. Capacity To Ship Packages Within D Days (LC #1011) | Medium
    // Min capacity to ship all packages in d days.
    // ────────────────────────────────────────────────────────────────
    public int shipWithinDays(int[] weights, int days) {
        int low = 0, high = 0;
        for (int w : weights) {
            low = Math.max(low, w);
            high += w;
        }
        while (low < high) {
            int mid = low + (high - low) / 2;
            int daysNeeded = 1, load = 0;
            for (int w : weights) {
                if (load + w > mid) {
                    daysNeeded++;
                    load = 0;
                }
                load += w;
            }
            if (daysNeeded <= days) high = mid;
            else low = mid + 1;
        }
        return low;
    }
    // Time: O(n * log(sum)) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 14. Koko Eating Bananas (LC #875) | Medium
    // Min eating speed to finish all bananas in h hours.
    // ────────────────────────────────────────────────────────────────
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1, high = 0;
        for (int p : piles) high = Math.max(high, p);
        while (low < high) {
            int mid = low + (high - low) / 2;
            int hours = 0;
            for (int p : piles) hours += (p + mid - 1) / mid; // ceil division
            if (hours <= h) high = mid;
            else low = mid + 1;
        }
        return low;
    }
    // Time: O(n * log(max)) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 15. Single Element in Sorted Array (LC #540) | Medium
    // Find the element that appears only once in sorted array.
    // ────────────────────────────────────────────────────────────────
    public int singleNonDuplicate(int[] nums) {
        int left = 0, right = nums.length - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (mid % 2 == 1) mid--; // ensure mid is even
            if (nums[mid] == nums[mid + 1]) left = mid + 2;
            else right = mid;
        }
        return nums[left];
    }
    // Time: O(log n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 16. Search a 2D Matrix (LC #74) | Medium
    // Sorted matrix (each row's first > prev row's last). Find target.
    // ────────────────────────────────────────────────────────────────
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length, n = matrix[0].length;
        int left = 0, right = m * n - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int val = matrix[mid / n][mid % n];
            if (val == target) return true;
            else if (val < target) left = mid + 1;
            else right = mid - 1;
        }
        return false;
    }
    // Time: O(log(m*n)) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 17. Search a 2D Matrix II (LC #240) | Medium
    // Each row and column is sorted. Find target.
    // ────────────────────────────────────────────────────────────────
    public boolean searchMatrixII(int[][] matrix, int target) {
        int row = 0, col = matrix[0].length - 1;
        while (row < matrix.length && col >= 0) {
            if (matrix[row][col] == target) return true;
            else if (matrix[row][col] > target) col--;
            else row++;
        }
        return false;
    }
    // Time: O(m + n) | Space: O(1)
}
