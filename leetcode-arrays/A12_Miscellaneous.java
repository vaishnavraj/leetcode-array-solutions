package leetcodearrays;

import java.util.*;

/**
 * ========================================================================
 *  LEETCODE ARRAY PROBLEMS — PATTERN 12: MISCELLANEOUS / SIMULATION / MATH
 * ========================================================================
 */
public class A12_Miscellaneous {

    // ────────────────────────────────────────────────────────────────
    // 1. Pascal's Triangle (LC #118) | Easy
    // Generate the first numRows of Pascal's triangle.
    // ────────────────────────────────────────────────────────────────
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> result = new ArrayList<>();
        for (int i = 0; i < numRows; i++) {
            List<Integer> row = new ArrayList<>();
            for (int j = 0; j <= i; j++) {
                if (j == 0 || j == i) row.add(1);
                else row.add(result.get(i - 1).get(j - 1) + result.get(i - 1).get(j));
            }
            result.add(row);
        }
        return result;
    }
    // Time: O(n²) | Space: O(n²)


    // ────────────────────────────────────────────────────────────────
    // 2. Pascal's Triangle II (LC #119) | Easy
    // Return the rowIndex-th (0-indexed) row.
    // ────────────────────────────────────────────────────────────────
    public List<Integer> getRow(int rowIndex) {
        List<Integer> row = new ArrayList<>();
        row.add(1);
        for (int i = 1; i <= rowIndex; i++) {
            row.add((int) ((long) row.get(i - 1) * (rowIndex - i + 1) / i));
        }
        return row;
    }
    // Time: O(n) | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 3. Rotate Array (LC #189) | Medium
    // Rotate array to the right by k steps.
    // ────────────────────────────────────────────────────────────────
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k %= n;
        reverse(nums, 0, n - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, n - 1);
    }
    private void reverse(int[] nums, int start, int end) {
        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 4. Shuffle an Array (LC #384) | Medium
    // Fisher-Yates shuffle.
    // ────────────────────────────────────────────────────────────────
    static class ShuffleArray {
        private int[] original;
        private Random rand;

        public ShuffleArray(int[] nums) {
            original = nums.clone();
            rand = new Random();
        }
        public int[] reset() { return original.clone(); }
        public int[] shuffle() {
            int[] arr = original.clone();
            for (int i = arr.length - 1; i > 0; i--) {
                int j = rand.nextInt(i + 1);
                int temp = arr[i]; arr[i] = arr[j]; arr[j] = temp;
            }
            return arr;
        }
    }
    // Time: O(n) per shuffle | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 5. Plus One (LC #66) | Easy
    // Add one to a number represented as array of digits.
    // ────────────────────────────────────────────────────────────────
    public int[] plusOne(int[] digits) {
        for (int i = digits.length - 1; i >= 0; i--) {
            if (digits[i] < 9) {
                digits[i]++;
                return digits;
            }
            digits[i] = 0;
        }
        int[] result = new int[digits.length + 1];
        result[0] = 1;
        return result;
    }
    // Time: O(n) | Space: O(1) or O(n) for carry


    // ────────────────────────────────────────────────────────────────
    // 6. Monotonic Array (LC #896) | Easy
    // Check if array is monotone increasing or decreasing.
    // ────────────────────────────────────────────────────────────────
    public boolean isMonotonic(int[] nums) {
        boolean increasing = true, decreasing = true;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > nums[i - 1]) decreasing = false;
            if (nums[i] < nums[i - 1]) increasing = false;
        }
        return increasing || decreasing;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 7. Check If N and Its Double Exist (LC #1346) | Easy
    // Check if there exist i, j such that arr[i] == 2 * arr[j].
    // ────────────────────────────────────────────────────────────────
    public boolean checkIfExist(int[] arr) {
        Set<Integer> seen = new HashSet<>();
        for (int num : arr) {
            if (seen.contains(2 * num) || (num % 2 == 0 && seen.contains(num / 2)))
                return true;
            seen.add(num);
        }
        return false;
    }
    // Time: O(n) | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 8. Third Maximum Number (LC #414) | Easy
    // Find the third distinct maximum number.
    // ────────────────────────────────────────────────────────────────
    public int thirdMax(int[] nums) {
        Long first = null, second = null, third = null;
        for (int num : nums) {
            Long n = (long) num;
            if (n.equals(first) || n.equals(second) || n.equals(third)) continue;
            if (first == null || n > first) {
                third = second; second = first; first = n;
            } else if (second == null || n > second) {
                third = second; second = n;
            } else if (third == null || n > third) {
                third = n;
            }
        }
        return third != null ? third.intValue() : first.intValue();
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 9. Array Partition (LC #561) | Easy
    // Pair integers to maximize sum of min(a, b).
    // ────────────────────────────────────────────────────────────────
    public int arrayPairSum(int[] nums) {
        Arrays.sort(nums);
        int sum = 0;
        for (int i = 0; i < nums.length; i += 2) sum += nums[i];
        return sum;
    }
    // Time: O(n log n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 10. Find the Duplicate Number (LC #287) | Medium
    // n+1 integers in [1, n]. Find the duplicate.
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
    // 11. Maximum Points You Can Obtain from Cards (LC #1423) | Medium
    // Pick k cards from front or back to maximize sum.
    // ────────────────────────────────────────────────────────────────
    public int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length;
        int totalSum = 0;
        for (int c : cardPoints) totalSum += c;
        if (k == n) return totalSum;
        // Find minimum subarray of size n - k
        int windowSize = n - k;
        int windowSum = 0;
        for (int i = 0; i < windowSize; i++) windowSum += cardPoints[i];
        int minWindowSum = windowSum;
        for (int i = windowSize; i < n; i++) {
            windowSum += cardPoints[i] - cardPoints[i - windowSize];
            minWindowSum = Math.min(minWindowSum, windowSum);
        }
        return totalSum - minWindowSum;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 12. Richest Customer Wealth (LC #1672) | Easy
    // Max wealth among customers (2D array row sums).
    // ────────────────────────────────────────────────────────────────
    public int maximumWealth(int[][] accounts) {
        int maxWealth = 0;
        for (int[] customer : accounts) {
            int wealth = 0;
            for (int bank : customer) wealth += bank;
            maxWealth = Math.max(maxWealth, wealth);
        }
        return maxWealth;
    }
    // Time: O(m*n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 13. Kids With the Greatest Number of Candies (LC #1431) | Easy
    // ────────────────────────────────────────────────────────────────
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int max = 0;
        for (int c : candies) max = Math.max(max, c);
        List<Boolean> result = new ArrayList<>();
        for (int c : candies) result.add(c + extraCandies >= max);
        return result;
    }
    // Time: O(n) | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 14. Number of Good Pairs (LC #1512) | Easy
    // Count pairs (i, j) where i < j and nums[i] == nums[j].
    // ────────────────────────────────────────────────────────────────
    public int numIdenticalPairs(int[] nums) {
        Map<Integer, Integer> count = new HashMap<>();
        int pairs = 0;
        for (int num : nums) {
            int c = count.getOrDefault(num, 0);
            pairs += c;
            count.put(num, c + 1);
        }
        return pairs;
    }
    // Time: O(n) | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 15. Shuffle the Array (LC #1470) | Easy
    // Given [x1,x2,...,xn,y1,y2,...,yn] return [x1,y1,x2,y2,...].
    // ────────────────────────────────────────────────────────────────
    public int[] shuffle(int[] nums, int n) {
        int[] result = new int[2 * n];
        for (int i = 0; i < n; i++) {
            result[2 * i] = nums[i];
            result[2 * i + 1] = nums[n + i];
        }
        return result;
    }
    // Time: O(n) | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 16. Build Array from Permutation (LC #1920) | Easy
    // Return ans[i] = nums[nums[i]].
    // ────────────────────────────────────────────────────────────────
    public int[] buildArray(int[] nums) {
        int n = nums.length;
        // Encode both old and new values: nums[i] = nums[i] + n * (nums[nums[i]] % n)
        for (int i = 0; i < n; i++) {
            nums[i] = nums[i] + n * (nums[nums[i]] % n);
        }
        for (int i = 0; i < n; i++) {
            nums[i] /= n;
        }
        return nums;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 17. Concatenation of Array (LC #1929) | Easy
    // Return array that is concatenation of nums with itself.
    // ────────────────────────────────────────────────────────────────
    public int[] getConcatenation(int[] nums) {
        int n = nums.length;
        int[] result = new int[2 * n];
        for (int i = 0; i < n; i++) {
            result[i] = nums[i];
            result[i + n] = nums[i];
        }
        return result;
    }
    // Time: O(n) | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 18. Can Place Flowers (LC #605) | Easy
    // Can n new flowers be planted?
    // ────────────────────────────────────────────────────────────────
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        for (int i = 0; i < flowerbed.length && n > 0; i++) {
            if (flowerbed[i] == 0
                    && (i == 0 || flowerbed[i - 1] == 0)
                    && (i == flowerbed.length - 1 || flowerbed[i + 1] == 0)) {
                flowerbed[i] = 1;
                n--;
            }
        }
        return n <= 0;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 19. Maximum Number of Balloons (LC #1189) | Easy
    // Max number of times you can spell "balloon" from text.
    // ────────────────────────────────────────────────────────────────
    public int maxNumberOfBalloons(String text) {
        int[] count = new int[26];
        for (char c : text.toCharArray()) count[c - 'a']++;
        int result = count['b' - 'a'];
        result = Math.min(result, count['a' - 'a']);
        result = Math.min(result, count['l' - 'a'] / 2);
        result = Math.min(result, count['o' - 'a'] / 2);
        result = Math.min(result, count['n' - 'a']);
        return result;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 20. Design HashMap (LC #706) | Easy
    // ────────────────────────────────────────────────────────────────
    static class MyHashMap {
        private int[] data;
        public MyHashMap() {
            data = new int[1_000_001];
            Arrays.fill(data, -1);
        }
        public void put(int key, int value) { data[key] = value; }
        public int get(int key) { return data[key]; }
        public void remove(int key) { data[key] = -1; }
    }
    // Time: O(1) all ops | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 21. Subarray Sum Equals K (see PrefixSum file for HashMap approach)
    //     Repeated here with a brute force note: prefer prefix sum approach.
    // ────────────────────────────────────────────────────────────────


    // ────────────────────────────────────────────────────────────────
    // 22. Count Primes (LC #204) | Medium — Sieve of Eratosthenes
    // Count primes less than n.
    // ────────────────────────────────────────────────────────────────
    public int countPrimes(int n) {
        if (n <= 2) return 0;
        boolean[] notPrime = new boolean[n];
        int count = 0;
        for (int i = 2; i < n; i++) {
            if (!notPrime[i]) {
                count++;
                if ((long) i * i < n) {
                    for (int j = i * i; j < n; j += i) {
                        notPrime[j] = true;
                    }
                }
            }
        }
        return count;
    }
    // Time: O(n log log n) | Space: O(n)
}
