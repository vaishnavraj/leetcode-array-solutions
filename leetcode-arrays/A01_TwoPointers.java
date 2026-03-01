package leetcodearrays;

import java.util.*;

/**
 * ========================================================================
 *  LEETCODE ARRAY PROBLEMS — PATTERN 1: TWO POINTERS
 * ========================================================================
 */
public class A01_TwoPointers {

    // ────────────────────────────────────────────────────────────────
    // 1. Two Sum (LC #1) | Easy
    // Given an array and target, return indices of two numbers that add up to target.
    // ────────────────────────────────────────────────────────────────
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }
            map.put(nums[i], i);
        }
        return new int[]{};
    }
    // Time: O(n) | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 2. Two Sum II – Sorted Array (LC #167) | Medium
    // Array is sorted. Return 1-indexed positions.
    // ────────────────────────────────────────────────────────────────
    public int[] twoSumSorted(int[] numbers, int target) {
        int left = 0, right = numbers.length - 1;
        while (left < right) {
            int sum = numbers[left] + numbers[right];
            if (sum == target) return new int[]{left + 1, right + 1};
            else if (sum < target) left++;
            else right--;
        }
        return new int[]{};
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 3. Three Sum (LC #15) | Medium
    // Find all unique triplets that sum to zero.
    // ────────────────────────────────────────────────────────────────
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            int left = i + 1, right = nums.length - 1;
            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (sum == 0) {
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    while (left < right && nums[left] == nums[left + 1]) left++;
                    while (left < right && nums[right] == nums[right - 1]) right--;
                    left++;
                    right--;
                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return result;
    }
    // Time: O(n²) | Space: O(1) excluding output


    // ────────────────────────────────────────────────────────────────
    // 4. Three Sum Closest (LC #16) | Medium
    // Find three integers whose sum is closest to target.
    // ────────────────────────────────────────────────────────────────
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int closest = nums[0] + nums[1] + nums[2];
        for (int i = 0; i < nums.length - 2; i++) {
            int left = i + 1, right = nums.length - 1;
            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (Math.abs(sum - target) < Math.abs(closest - target)) {
                    closest = sum;
                }
                if (sum < target) left++;
                else if (sum > target) right--;
                else return target;
            }
        }
        return closest;
    }
    // Time: O(n²) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 5. Four Sum (LC #18) | Medium
    // Find all unique quadruplets that sum to target.
    // ────────────────────────────────────────────────────────────────
    public List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        int n = nums.length;
        for (int i = 0; i < n - 3; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            for (int j = i + 1; j < n - 2; j++) {
                if (j > i + 1 && nums[j] == nums[j - 1]) continue;
                int left = j + 1, right = n - 1;
                while (left < right) {
                    long sum = (long) nums[i] + nums[j] + nums[left] + nums[right];
                    if (sum == target) {
                        result.add(Arrays.asList(nums[i], nums[j], nums[left], nums[right]));
                        while (left < right && nums[left] == nums[left + 1]) left++;
                        while (left < right && nums[right] == nums[right - 1]) right--;
                        left++;
                        right--;
                    } else if (sum < target) left++;
                    else right--;
                }
            }
        }
        return result;
    }
    // Time: O(n³) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 6. Remove Duplicates from Sorted Array (LC #26) | Easy
    // Remove duplicates in-place, return new length.
    // ────────────────────────────────────────────────────────────────
    public int removeDuplicates(int[] nums) {
        if (nums.length == 0) return 0;
        int slow = 0;
        for (int fast = 1; fast < nums.length; fast++) {
            if (nums[fast] != nums[slow]) {
                slow++;
                nums[slow] = nums[fast];
            }
        }
        return slow + 1;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 7. Remove Duplicates from Sorted Array II (LC #80) | Medium
    // Allow at most 2 duplicates.
    // ────────────────────────────────────────────────────────────────
    public int removeDuplicatesII(int[] nums) {
        if (nums.length <= 2) return nums.length;
        int slow = 2;
        for (int fast = 2; fast < nums.length; fast++) {
            if (nums[fast] != nums[slow - 2]) {
                nums[slow] = nums[fast];
                slow++;
            }
        }
        return slow;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 8. Remove Element (LC #27) | Easy
    // Remove all instances of val in-place.
    // ────────────────────────────────────────────────────────────────
    public int removeElement(int[] nums, int val) {
        int slow = 0;
        for (int fast = 0; fast < nums.length; fast++) {
            if (nums[fast] != val) {
                nums[slow] = nums[fast];
                slow++;
            }
        }
        return slow;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 9. Move Zeroes (LC #283) | Easy
    // Move all zeroes to end, maintaining relative order.
    // ────────────────────────────────────────────────────────────────
    public void moveZeroes(int[] nums) {
        int slow = 0;
        for (int fast = 0; fast < nums.length; fast++) {
            if (nums[fast] != 0) {
                int temp = nums[slow];
                nums[slow] = nums[fast];
                nums[fast] = temp;
                slow++;
            }
        }
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 10. Sort Colors (LC #75) | Medium — Dutch National Flag
    // Sort array with values 0, 1, 2 in-place.
    // ────────────────────────────────────────────────────────────────
    public void sortColors(int[] nums) {
        int low = 0, mid = 0, high = nums.length - 1;
        while (mid <= high) {
            if (nums[mid] == 0) {
                swap(nums, low++, mid++);
            } else if (nums[mid] == 1) {
                mid++;
            } else {
                swap(nums, mid, high--);
            }
        }
    }
    private void swap(int[] nums, int i, int j) {
        int temp = nums[i]; nums[i] = nums[j]; nums[j] = temp;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 11. Container With Most Water (LC #11) | Medium
    // Find two lines that form container holding most water.
    // ────────────────────────────────────────────────────────────────
    public int maxArea(int[] height) {
        int left = 0, right = height.length - 1, maxWater = 0;
        while (left < right) {
            int w = right - left;
            int h = Math.min(height[left], height[right]);
            maxWater = Math.max(maxWater, w * h);
            if (height[left] < height[right]) left++;
            else right--;
        }
        return maxWater;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 12. Trapping Rain Water (LC #42) | Hard
    // Compute how much water the elevation map can trap.
    // ────────────────────────────────────────────────────────────────
    public int trap(int[] height) {
        int left = 0, right = height.length - 1;
        int leftMax = 0, rightMax = 0, water = 0;
        while (left < right) {
            if (height[left] < height[right]) {
                leftMax = Math.max(leftMax, height[left]);
                water += leftMax - height[left];
                left++;
            } else {
                rightMax = Math.max(rightMax, height[right]);
                water += rightMax - height[right];
                right--;
            }
        }
        return water;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 13. Squares of a Sorted Array (LC #977) | Easy
    // Given sorted array, return sorted array of squares.
    // ────────────────────────────────────────────────────────────────
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        int left = 0, right = n - 1, pos = n - 1;
        while (left <= right) {
            if (Math.abs(nums[left]) > Math.abs(nums[right])) {
                result[pos] = nums[left] * nums[left];
                left++;
            } else {
                result[pos] = nums[right] * nums[right];
                right--;
            }
            pos--;
        }
        return result;
    }
    // Time: O(n) | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 14. Reverse String (LC #344) | Easy
    // Reverse array of chars in-place.
    // ────────────────────────────────────────────────────────────────
    public void reverseString(char[] s) {
        int left = 0, right = s.length - 1;
        while (left < right) {
            char temp = s[left];
            s[left] = s[right];
            s[right] = temp;
            left++;
            right--;
        }
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 15. Boats to Save People (LC #881) | Medium
    // Min boats needed. Each boat carries max 2 people with weight limit.
    // ────────────────────────────────────────────────────────────────
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int left = 0, right = people.length - 1, boats = 0;
        while (left <= right) {
            if (people[left] + people[right] <= limit) left++;
            right--;
            boats++;
        }
        return boats;
    }
    // Time: O(n log n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 16. Next Permutation (LC #31) | Medium
    // Rearrange to next lexicographically greater permutation.
    // ────────────────────────────────────────────────────────────────
    public void nextPermutation(int[] nums) {
        int n = nums.length, i = n - 2;
        // Step 1: find first decreasing element from right
        while (i >= 0 && nums[i] >= nums[i + 1]) i--;
        // Step 2: swap with next larger element
        if (i >= 0) {
            int j = n - 1;
            while (nums[j] <= nums[i]) j--;
            swap(nums, i, j);
        }
        // Step 3: reverse the suffix
        int left = i + 1, right = n - 1;
        while (left < right) {
            swap(nums, left++, right--);
        }
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 17. Partition Labels (LC #763) | Medium
    // Partition string so each letter appears in at most one part.
    // ────────────────────────────────────────────────────────────────
    public List<Integer> partitionLabels(String s) {
        int[] last = new int[26];
        for (int i = 0; i < s.length(); i++) {
            last[s.charAt(i) - 'a'] = i;
        }
        List<Integer> result = new ArrayList<>();
        int start = 0, end = 0;
        for (int i = 0; i < s.length(); i++) {
            end = Math.max(end, last[s.charAt(i) - 'a']);
            if (i == end) {
                result.add(end - start + 1);
                start = i + 1;
            }
        }
        return result;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 18. Backspace String Compare (LC #844) | Easy
    // Given two strings with '#' as backspace, check if they are equal.
    // ────────────────────────────────────────────────────────────────
    public boolean backspaceCompare(String s, String t) {
        int i = s.length() - 1, j = t.length() - 1;
        int skipS = 0, skipT = 0;
        while (i >= 0 || j >= 0) {
            while (i >= 0) {
                if (s.charAt(i) == '#') { skipS++; i--; }
                else if (skipS > 0) { skipS--; i--; }
                else break;
            }
            while (j >= 0) {
                if (t.charAt(j) == '#') { skipT++; j--; }
                else if (skipT > 0) { skipT--; j--; }
                else break;
            }
            if (i >= 0 && j >= 0 && s.charAt(i) != t.charAt(j)) return false;
            if ((i >= 0) != (j >= 0)) return false;
            i--; j--;
        }
        return true;
    }
    // Time: O(n) | Space: O(1)
}
