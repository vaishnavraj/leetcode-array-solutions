package leetcodearrays;

import java.util.*;

/**
 * ========================================================================
 *  LEETCODE ARRAY PROBLEMS — PATTERN 4: PREFIX SUM
 * ========================================================================
 */
public class A04_PrefixSum {

    // ────────────────────────────────────────────────────────────────
    // 1. Running Sum of 1d Array (LC #1480) | Easy
    // Return running sum of nums.
    // ────────────────────────────────────────────────────────────────
    public int[] runningSum(int[] nums) {
        for (int i = 1; i < nums.length; i++) {
            nums[i] += nums[i - 1];
        }
        return nums;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 2. Range Sum Query – Immutable (LC #303) | Easy
    // Given an array, answer range sum queries efficiently.
    // ────────────────────────────────────────────────────────────────
    static class NumArray {
        private int[] prefix;
        public NumArray(int[] nums) {
            prefix = new int[nums.length + 1];
            for (int i = 0; i < nums.length; i++) {
                prefix[i + 1] = prefix[i] + nums[i];
            }
        }
        public int sumRange(int left, int right) {
            return prefix[right + 1] - prefix[left];
        }
    }
    // Time: O(1) per query, O(n) build | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 3. Range Sum Query 2D – Immutable (LC #304) | Medium
    // 2D prefix sum for rectangle sum queries.
    // ────────────────────────────────────────────────────────────────
    static class NumMatrix {
        private int[][] prefix;
        public NumMatrix(int[][] matrix) {
            int m = matrix.length, n = matrix[0].length;
            prefix = new int[m + 1][n + 1];
            for (int i = 1; i <= m; i++) {
                for (int j = 1; j <= n; j++) {
                    prefix[i][j] = matrix[i - 1][j - 1]
                            + prefix[i - 1][j] + prefix[i][j - 1] - prefix[i - 1][j - 1];
                }
            }
        }
        public int sumRegion(int row1, int col1, int row2, int col2) {
            return prefix[row2 + 1][col2 + 1] - prefix[row1][col2 + 1]
                    - prefix[row2 + 1][col1] + prefix[row1][col1];
        }
    }
    // Time: O(1) per query, O(m*n) build | Space: O(m*n)


    // ────────────────────────────────────────────────────────────────
    // 4. Subarray Sum Equals K (LC #560) | Medium
    // Count subarrays with sum equal to k.
    // ────────────────────────────────────────────────────────────────
    public int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0, 1);
        int sum = 0, count = 0;
        for (int num : nums) {
            sum += num;
            count += prefixCount.getOrDefault(sum - k, 0);
            prefixCount.merge(sum, 1, Integer::sum);
        }
        return count;
    }
    // Time: O(n) | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 5. Continuous Subarray Sum (LC #523) | Medium
    // Check if there's a subarray of size >= 2 whose sum is multiple of k.
    // ────────────────────────────────────────────────────────────────
    public boolean checkSubarraySum(int[] nums, int k) {
        Map<Integer, Integer> remainderIndex = new HashMap<>();
        remainderIndex.put(0, -1);
        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            int rem = sum % k;
            if (remainderIndex.containsKey(rem)) {
                if (i - remainderIndex.get(rem) >= 2) return true;
            } else {
                remainderIndex.put(rem, i);
            }
        }
        return false;
    }
    // Time: O(n) | Space: O(min(n, k))


    // ────────────────────────────────────────────────────────────────
    // 6. Subarray Sums Divisible by K (LC #974) | Medium
    // Count subarrays whose sum is divisible by k.
    // ────────────────────────────────────────────────────────────────
    public int subarraysDivByK(int[] nums, int k) {
        int[] remainderCount = new int[k];
        remainderCount[0] = 1;
        int sum = 0, count = 0;
        for (int num : nums) {
            sum += num;
            int rem = ((sum % k) + k) % k; // handle negative
            count += remainderCount[rem];
            remainderCount[rem]++;
        }
        return count;
    }
    // Time: O(n) | Space: O(k)


    // ────────────────────────────────────────────────────────────────
    // 7. Product of Array Except Self (LC #238) | Medium
    // Return array where each element is product of all others.
    // ────────────────────────────────────────────────────────────────
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        // Left prefix products
        result[0] = 1;
        for (int i = 1; i < n; i++) {
            result[i] = result[i - 1] * nums[i - 1];
        }
        // Right prefix products (accumulated in a variable)
        int right = 1;
        for (int i = n - 1; i >= 0; i--) {
            result[i] *= right;
            right *= nums[i];
        }
        return result;
    }
    // Time: O(n) | Space: O(1) excluding output


    // ────────────────────────────────────────────────────────────────
    // 8. Find Pivot Index (LC #724) | Easy
    // Find index where left sum == right sum.
    // ────────────────────────────────────────────────────────────────
    public int pivotIndex(int[] nums) {
        int totalSum = 0;
        for (int num : nums) totalSum += num;
        int leftSum = 0;
        for (int i = 0; i < nums.length; i++) {
            if (leftSum == totalSum - leftSum - nums[i]) return i;
            leftSum += nums[i];
        }
        return -1;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 9. Contiguous Array (LC #525) | Medium
    // Find longest subarray with equal number of 0 and 1.
    // ────────────────────────────────────────────────────────────────
    public int findMaxLength(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);
        int maxLen = 0, count = 0;
        for (int i = 0; i < nums.length; i++) {
            count += (nums[i] == 1) ? 1 : -1;
            if (map.containsKey(count)) {
                maxLen = Math.max(maxLen, i - map.get(count));
            } else {
                map.put(count, i);
            }
        }
        return maxLen;
    }
    // Time: O(n) | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 10. Maximum Size Subarray Sum Equals k (LC #325) | Medium (Premium)
    // Find the max length subarray with sum equal to k.
    // ────────────────────────────────────────────────────────────────
    public int maxSubArrayLen(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);
        int sum = 0, maxLen = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            if (map.containsKey(sum - k)) {
                maxLen = Math.max(maxLen, i - map.get(sum - k));
            }
            map.putIfAbsent(sum, i);
        }
        return maxLen;
    }
    // Time: O(n) | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 11. Number of Sub-arrays With Odd Sum (LC #1524) | Medium
    // Count subarrays with odd sum (result mod 10^9+7).
    // ────────────────────────────────────────────────────────────────
    public int numOfSubarrays(int[] arr) {
        int MOD = 1_000_000_007;
        int sum = 0, oddCount = 0, evenCount = 1; // prefix sum = 0 is even
        long result = 0;
        for (int num : arr) {
            sum += num;
            if (sum % 2 == 0) {
                result += oddCount;
                evenCount++;
            } else {
                result += evenCount;
                oddCount++;
            }
            result %= MOD;
        }
        return (int) result;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 12. Make Sum Divisible by P (LC #1590) | Medium
    // Remove smallest subarray so remaining sum is divisible by p.
    // ────────────────────────────────────────────────────────────────
    public int minSubarray(int[] nums, int p) {
        long totalSum = 0;
        for (int num : nums) totalSum += num;
        int target = (int) (totalSum % p);
        if (target == 0) return 0;

        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);
        int prefixMod = 0, minLen = nums.length;
        for (int i = 0; i < nums.length; i++) {
            prefixMod = (int) ((prefixMod + nums[i]) % p);
            int need = (prefixMod - target + p) % p;
            if (map.containsKey(need)) {
                minLen = Math.min(minLen, i - map.get(need));
            }
            map.put(prefixMod, i);
        }
        return minLen == nums.length ? -1 : minLen;
    }
    // Time: O(n) | Space: O(n)
}
