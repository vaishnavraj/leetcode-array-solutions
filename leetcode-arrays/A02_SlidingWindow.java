package leetcodearrays;

import java.util.*;

/**
 * ========================================================================
 *  LEETCODE ARRAY PROBLEMS — PATTERN 2: SLIDING WINDOW
 * ========================================================================
 */
public class A02_SlidingWindow {

    // ────────────────────────────────────────────────────────────────
    // 1. Best Time to Buy and Sell Stock (LC #121) | Easy
    // Find max profit with one buy and one sell.
    // ────────────────────────────────────────────────────────────────
    public int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE, maxProfit = 0;
        for (int price : prices) {
            minPrice = Math.min(minPrice, price);
            maxProfit = Math.max(maxProfit, price - minPrice);
        }
        return maxProfit;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 2. Maximum Subarray (LC #53) | Medium — Kadane's Algorithm
    // Find the contiguous subarray with the largest sum.
    // ────────────────────────────────────────────────────────────────
    public int maxSubArray(int[] nums) {
        int current = nums[0], max = nums[0];
        for (int i = 1; i < nums.length; i++) {
            current = Math.max(nums[i], current + nums[i]);
            max = Math.max(max, current);
        }
        return max;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 3. Maximum Sum Subarray of Size K (Classic) | Easy
    // Find maximum sum of any contiguous subarray of size k.
    // ────────────────────────────────────────────────────────────────
    public int maxSumSubarrayOfSizeK(int[] nums, int k) {
        int windowSum = 0, maxSum = 0;
        for (int i = 0; i < nums.length; i++) {
            windowSum += nums[i];
            if (i >= k) windowSum -= nums[i - k];
            if (i >= k - 1) maxSum = Math.max(maxSum, windowSum);
        }
        return maxSum;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 4. Minimum Size Subarray Sum (LC #209) | Medium
    // Find minimal length subarray with sum >= target.
    // ────────────────────────────────────────────────────────────────
    public int minSubArrayLen(int target, int[] nums) {
        int left = 0, sum = 0, minLen = Integer.MAX_VALUE;
        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];
            while (sum >= target) {
                minLen = Math.min(minLen, right - left + 1);
                sum -= nums[left++];
            }
        }
        return minLen == Integer.MAX_VALUE ? 0 : minLen;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 5. Longest Substring Without Repeating Characters (LC #3) | Medium
    // Find length of longest substring without repeating chars.
    // ────────────────────────────────────────────────────────────────
    public int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> map = new HashMap<>();
        int left = 0, maxLen = 0;
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            if (map.containsKey(c)) {
                left = Math.max(left, map.get(c) + 1);
            }
            map.put(c, right);
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }
    // Time: O(n) | Space: O(min(m,n))


    // ────────────────────────────────────────────────────────────────
    // 6. Fruit Into Baskets (LC #904) | Medium
    // Max fruits you can collect with two baskets (at most 2 types).
    // ────────────────────────────────────────────────────────────────
    public int totalFruit(int[] fruits) {
        Map<Integer, Integer> basket = new HashMap<>();
        int left = 0, maxCount = 0;
        for (int right = 0; right < fruits.length; right++) {
            basket.merge(fruits[right], 1, Integer::sum);
            while (basket.size() > 2) {
                int leftFruit = fruits[left];
                basket.put(leftFruit, basket.get(leftFruit) - 1);
                if (basket.get(leftFruit) == 0) basket.remove(leftFruit);
                left++;
            }
            maxCount = Math.max(maxCount, right - left + 1);
        }
        return maxCount;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 7. Longest Repeating Character Replacement (LC #424) | Medium
    // Max length substring with same letter after at most k replacements.
    // ────────────────────────────────────────────────────────────────
    public int characterReplacement(String s, int k) {
        int[] count = new int[26];
        int left = 0, maxFreq = 0, maxLen = 0;
        for (int right = 0; right < s.length(); right++) {
            count[s.charAt(right) - 'A']++;
            maxFreq = Math.max(maxFreq, count[s.charAt(right) - 'A']);
            while ((right - left + 1) - maxFreq > k) {
                count[s.charAt(left) - 'A']--;
                left++;
            }
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 8. Max Consecutive Ones III (LC #1004) | Medium
    // Max consecutive 1's if you can flip at most k 0's.
    // ────────────────────────────────────────────────────────────────
    public int longestOnes(int[] nums, int k) {
        int left = 0, maxLen = 0, zeroCount = 0;
        for (int right = 0; right < nums.length; right++) {
            if (nums[right] == 0) zeroCount++;
            while (zeroCount > k) {
                if (nums[left] == 0) zeroCount--;
                left++;
            }
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 9. Subarray Product Less Than K (LC #713) | Medium
    // Count subarrays where product of all elements < k.
    // ────────────────────────────────────────────────────────────────
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        if (k <= 1) return 0;
        int left = 0, product = 1, count = 0;
        for (int right = 0; right < nums.length; right++) {
            product *= nums[right];
            while (product >= k) {
                product /= nums[left++];
            }
            count += right - left + 1;
        }
        return count;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 10. Sliding Window Maximum (LC #239) | Hard
    // Return max in each sliding window of size k.
    // ────────────────────────────────────────────────────────────────
    public int[] maxSlidingWindow(int[] nums, int k) {
        if (nums.length == 0 || k == 0) return new int[0];
        int n = nums.length;
        int[] result = new int[n - k + 1];
        Deque<Integer> deque = new ArrayDeque<>(); // stores indices
        for (int i = 0; i < n; i++) {
            // Remove indices out of window
            while (!deque.isEmpty() && deque.peekFirst() < i - k + 1) {
                deque.pollFirst();
            }
            // Remove smaller elements
            while (!deque.isEmpty() && nums[deque.peekLast()] < nums[i]) {
                deque.pollLast();
            }
            deque.offerLast(i);
            if (i >= k - 1) {
                result[i - k + 1] = nums[deque.peekFirst()];
            }
        }
        return result;
    }
    // Time: O(n) | Space: O(k)


    // ────────────────────────────────────────────────────────────────
    // 11. Minimum Window Substring (LC #76) | Hard
    // Find minimum window in s that contains all characters of t.
    // ────────────────────────────────────────────────────────────────
    public String minWindow(String s, String t) {
        if (s.length() < t.length()) return "";
        Map<Character, Integer> need = new HashMap<>();
        for (char c : t.toCharArray()) need.merge(c, 1, Integer::sum);

        int left = 0, matched = 0, minLen = Integer.MAX_VALUE, start = 0;
        Map<Character, Integer> window = new HashMap<>();

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            window.merge(c, 1, Integer::sum);
            if (need.containsKey(c) && window.get(c).intValue() == need.get(c).intValue()) {
                matched++;
            }
            while (matched == need.size()) {
                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    start = left;
                }
                char leftChar = s.charAt(left);
                if (need.containsKey(leftChar) && window.get(leftChar).intValue() == need.get(leftChar).intValue()) {
                    matched--;
                }
                window.put(leftChar, window.get(leftChar) - 1);
                left++;
            }
        }
        return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);
    }
    // Time: O(m + n) | Space: O(m + n)


    // ────────────────────────────────────────────────────────────────
    // 12. Find All Anagrams in a String (LC #438) | Medium
    // Find all start indices of anagrams of p in s.
    // ────────────────────────────────────────────────────────────────
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> result = new ArrayList<>();
        if (s.length() < p.length()) return result;
        int[] pCount = new int[26], sCount = new int[26];
        for (char c : p.toCharArray()) pCount[c - 'a']++;

        for (int i = 0; i < s.length(); i++) {
            sCount[s.charAt(i) - 'a']++;
            if (i >= p.length()) sCount[s.charAt(i - p.length()) - 'a']--;
            if (Arrays.equals(sCount, pCount)) result.add(i - p.length() + 1);
        }
        return result;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 13. Permutation in String (LC #567) | Medium
    // Check if s2 contains a permutation of s1.
    // ────────────────────────────────────────────────────────────────
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) return false;
        int[] count = new int[26];
        for (char c : s1.toCharArray()) count[c - 'a']++;
        for (int i = 0; i < s2.length(); i++) {
            count[s2.charAt(i) - 'a']--;
            if (i >= s1.length()) count[s2.charAt(i - s1.length()) - 'a']++;
            if (allZero(count)) return true;
        }
        return false;
    }
    private boolean allZero(int[] count) {
        for (int c : count) if (c != 0) return false;
        return true;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 14. Grumpy Bookstore Owner (LC #1052) | Medium
    // Max customers that can be satisfied using secret technique for X minutes.
    // ────────────────────────────────────────────────────────────────
    public int maxSatisfied(int[] customers, int[] grumpy, int minutes) {
        int baseSatisfied = 0;
        for (int i = 0; i < customers.length; i++) {
            if (grumpy[i] == 0) baseSatisfied += customers[i];
        }
        // Find the window of size `minutes` that recovers the most grumpy customers
        int windowGain = 0, maxGain = 0;
        for (int i = 0; i < customers.length; i++) {
            if (grumpy[i] == 1) windowGain += customers[i];
            if (i >= minutes && grumpy[i - minutes] == 1) windowGain -= customers[i - minutes];
            maxGain = Math.max(maxGain, windowGain);
        }
        return baseSatisfied + maxGain;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 15. Count Number of Nice Subarrays (LC #1248) | Medium
    // Count subarrays with exactly k odd numbers.
    // ────────────────────────────────────────────────────────────────
    public int numberOfSubarrays(int[] nums, int k) {
        return atMostK(nums, k) - atMostK(nums, k - 1);
    }
    private int atMostK(int[] nums, int k) {
        int left = 0, count = 0, result = 0;
        for (int right = 0; right < nums.length; right++) {
            if (nums[right] % 2 == 1) count++;
            while (count > k) {
                if (nums[left] % 2 == 1) count--;
                left++;
            }
            result += right - left + 1;
        }
        return result;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 16. Subarrays with K Different Integers (LC #992) | Hard
    // Count subarrays with exactly k different integers.
    // ────────────────────────────────────────────────────────────────
    public int subarraysWithKDistinct(int[] nums, int k) {
        return atMostKDistinct(nums, k) - atMostKDistinct(nums, k - 1);
    }
    private int atMostKDistinct(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();
        int left = 0, result = 0;
        for (int right = 0; right < nums.length; right++) {
            count.merge(nums[right], 1, Integer::sum);
            while (count.size() > k) {
                int leftVal = nums[left];
                count.put(leftVal, count.get(leftVal) - 1);
                if (count.get(leftVal) == 0) count.remove(leftVal);
                left++;
            }
            result += right - left + 1;
        }
        return result;
    }
    // Time: O(n) | Space: O(k)


    // ────────────────────────────────────────────────────────────────
    // 17. Minimum Number of Flips to Make Binary String Alternating (LC #1888) | Medium
    // ────────────────────────────────────────────────────────────────
    public int minFlips(String s) {
        int n = s.length();
        s = s + s; // circular trick
        int diff1 = 0, diff2 = 0, minFlips = Integer.MAX_VALUE;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c - '0' != i % 2) diff1++;
            else diff2++;
            if (i >= n) {
                char old = s.charAt(i - n);
                if (old - '0' != (i - n) % 2) diff1--;
                else diff2--;
            }
            if (i >= n - 1) {
                minFlips = Math.min(minFlips, Math.min(diff1, diff2));
            }
        }
        return minFlips;
    }
    // Time: O(n) | Space: O(1)
}
