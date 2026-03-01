package leetcodearrays;

import java.util.*;

/**
 * ========================================================================
 *  LEETCODE ARRAY PROBLEMS — PATTERN 5: HASH MAP / SET
 * ========================================================================
 */
public class A05_HashMap {

    // ────────────────────────────────────────────────────────────────
    // 1. Contains Duplicate (LC #217) | Easy
    // Check if any value appears at least twice.
    // ────────────────────────────────────────────────────────────────
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int num : nums) {
            if (!seen.add(num)) return true;
        }
        return false;
    }
    // Time: O(n) | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 2. Contains Duplicate II (LC #219) | Easy
    // Check if there are two distinct indices i,j such that
    // nums[i]==nums[j] and |i-j| <= k.
    // ────────────────────────────────────────────────────────────────
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(nums[i]) && i - map.get(nums[i]) <= k) return true;
            map.put(nums[i], i);
        }
        return false;
    }
    // Time: O(n) | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 3. Longest Consecutive Sequence (LC #128) | Medium
    // Find length of longest consecutive elements sequence in O(n).
    // ────────────────────────────────────────────────────────────────
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) set.add(num);
        int maxLen = 0;
        for (int num : set) {
            if (!set.contains(num - 1)) { // start of a sequence
                int current = num, length = 1;
                while (set.contains(current + 1)) {
                    current++;
                    length++;
                }
                maxLen = Math.max(maxLen, length);
            }
        }
        return maxLen;
    }
    // Time: O(n) | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 4. Group Anagrams (LC #49) | Medium
    // Group strings that are anagrams of each other.
    // ────────────────────────────────────────────────────────────────
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for (String s : strs) {
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(map.values());
    }
    // Time: O(n * k log k) | Space: O(n * k)


    // ────────────────────────────────────────────────────────────────
    // 5. Top K Frequent Elements (LC #347) | Medium
    // Return the k most frequent elements.
    // ────────────────────────────────────────────────────────────────
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int num : nums) count.merge(num, 1, Integer::sum);

        // Bucket sort
        @SuppressWarnings("unchecked")
        List<Integer>[] buckets = new List[nums.length + 1];
        for (var entry : count.entrySet()) {
            int freq = entry.getValue();
            if (buckets[freq] == null) buckets[freq] = new ArrayList<>();
            buckets[freq].add(entry.getKey());
        }

        int[] result = new int[k];
        int idx = 0;
        for (int i = buckets.length - 1; i >= 0 && idx < k; i--) {
            if (buckets[i] != null) {
                for (int num : buckets[i]) {
                    result[idx++] = num;
                    if (idx == k) break;
                }
            }
        }
        return result;
    }
    // Time: O(n) | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 6. Valid Sudoku (LC #36) | Medium
    // Determine if a 9x9 Sudoku board is valid.
    // ────────────────────────────────────────────────────────────────
    public boolean isValidSudoku(char[][] board) {
        Set<String> seen = new HashSet<>();
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                char c = board[i][j];
                if (c == '.') continue;
                if (!seen.add(c + " in row " + i) ||
                    !seen.add(c + " in col " + j) ||
                    !seen.add(c + " in box " + i / 3 + "-" + j / 3)) {
                    return false;
                }
            }
        }
        return true;
    }
    // Time: O(1) (fixed 9x9) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 7. Encode and Decode Strings (LC #271) | Medium (Premium)
    // Design an algorithm to encode a list of strings to a single string.
    // ────────────────────────────────────────────────────────────────
    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String s : strs) {
            sb.append(s.length()).append('#').append(s);
        }
        return sb.toString();
    }
    public List<String> decode(String str) {
        List<String> result = new ArrayList<>();
        int i = 0;
        while (i < str.length()) {
            int j = str.indexOf('#', i);
            int len = Integer.parseInt(str.substring(i, j));
            result.add(str.substring(j + 1, j + 1 + len));
            i = j + 1 + len;
        }
        return result;
    }
    // Time: O(n) | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 8. First Missing Positive (LC #41) | Hard
    // Find smallest missing positive integer in O(n) time, O(1) space.
    // ────────────────────────────────────────────────────────────────
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;
        // Place each number in its correct position: nums[i] = i + 1
        for (int i = 0; i < n; i++) {
            while (nums[i] > 0 && nums[i] <= n && nums[nums[i] - 1] != nums[i]) {
                int temp = nums[nums[i] - 1];
                nums[nums[i] - 1] = nums[i];
                nums[i] = temp;
            }
        }
        for (int i = 0; i < n; i++) {
            if (nums[i] != i + 1) return i + 1;
        }
        return n + 1;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 9. Majority Element (LC #169) | Easy — Boyer-Moore Voting
    // Find element appearing more than n/2 times.
    // ────────────────────────────────────────────────────────────────
    public int majorityElement(int[] nums) {
        int candidate = nums[0], count = 1;
        for (int i = 1; i < nums.length; i++) {
            if (count == 0) {
                candidate = nums[i];
                count = 1;
            } else if (nums[i] == candidate) {
                count++;
            } else {
                count--;
            }
        }
        return candidate;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 10. Majority Element II (LC #229) | Medium
    // Find all elements appearing more than n/3 times.
    // ────────────────────────────────────────────────────────────────
    public List<Integer> majorityElementII(int[] nums) {
        int cand1 = 0, cand2 = 1, count1 = 0, count2 = 0;
        for (int num : nums) {
            if (num == cand1) count1++;
            else if (num == cand2) count2++;
            else if (count1 == 0) { cand1 = num; count1 = 1; }
            else if (count2 == 0) { cand2 = num; count2 = 1; }
            else { count1--; count2--; }
        }
        // Verify candidates
        count1 = 0; count2 = 0;
        for (int num : nums) {
            if (num == cand1) count1++;
            else if (num == cand2) count2++;
        }
        List<Integer> result = new ArrayList<>();
        if (count1 > nums.length / 3) result.add(cand1);
        if (count2 > nums.length / 3) result.add(cand2);
        return result;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 11. Intersection of Two Arrays (LC #349) | Easy
    // Return unique elements common to both arrays.
    // ────────────────────────────────────────────────────────────────
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> set1 = new HashSet<>();
        for (int n : nums1) set1.add(n);
        Set<Integer> result = new HashSet<>();
        for (int n : nums2) {
            if (set1.contains(n)) result.add(n);
        }
        return result.stream().mapToInt(Integer::intValue).toArray();
    }
    // Time: O(m + n) | Space: O(m + n)


    // ────────────────────────────────────────────────────────────────
    // 12. Intersection of Two Arrays II (LC #350) | Easy
    // Return intersection including duplicates.
    // ────────────────────────────────────────────────────────────────
    public int[] intersect(int[] nums1, int[] nums2) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int n : nums1) map.merge(n, 1, Integer::sum);
        List<Integer> result = new ArrayList<>();
        for (int n : nums2) {
            if (map.getOrDefault(n, 0) > 0) {
                result.add(n);
                map.put(n, map.get(n) - 1);
            }
        }
        return result.stream().mapToInt(Integer::intValue).toArray();
    }
    // Time: O(m + n) | Space: O(min(m, n))


    // ────────────────────────────────────────────────────────────────
    // 13. Find All Numbers Disappeared in Array (LC #448) | Easy
    // Given array of n integers where 1 ≤ a[i] ≤ n, find missing numbers.
    // ────────────────────────────────────────────────────────────────
    public List<Integer> findDisappearedNumbers(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            int idx = Math.abs(nums[i]) - 1;
            if (nums[idx] > 0) nums[idx] = -nums[idx];
        }
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > 0) result.add(i + 1);
        }
        return result;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 14. Find All Duplicates in Array (LC #442) | Medium
    // 1 ≤ a[i] ≤ n, some appear twice. Find all duplicates.
    // ────────────────────────────────────────────────────────────────
    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            int idx = Math.abs(nums[i]) - 1;
            if (nums[idx] < 0) result.add(idx + 1);
            else nums[idx] = -nums[idx];
        }
        return result;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 15. Single Number (LC #136) | Easy
    // Every element appears twice except one. Find it.
    // ────────────────────────────────────────────────────────────────
    public int singleNumber(int[] nums) {
        int xor = 0;
        for (int num : nums) xor ^= num;
        return xor;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 16. Single Number II (LC #137) | Medium
    // Every element appears three times except one.
    // ────────────────────────────────────────────────────────────────
    public int singleNumberII(int[] nums) {
        int ones = 0, twos = 0;
        for (int num : nums) {
            ones = (ones ^ num) & ~twos;
            twos = (twos ^ num) & ~ones;
        }
        return ones;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 17. Single Number III (LC #260) | Medium
    // Exactly two elements appear once, rest appear twice. Find both.
    // ────────────────────────────────────────────────────────────────
    public int[] singleNumberIII(int[] nums) {
        int xor = 0;
        for (int num : nums) xor ^= num;
        int diffBit = xor & (-xor); // rightmost set bit
        int a = 0, b = 0;
        for (int num : nums) {
            if ((num & diffBit) == 0) a ^= num;
            else b ^= num;
        }
        return new int[]{a, b};
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 18. Missing Number (LC #268) | Easy
    // Array of n distinct numbers in [0, n]. Find missing number.
    // ────────────────────────────────────────────────────────────────
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int expected = n * (n + 1) / 2;
        int actual = 0;
        for (int num : nums) actual += num;
        return expected - actual;
    }
    // Time: O(n) | Space: O(1)
}
