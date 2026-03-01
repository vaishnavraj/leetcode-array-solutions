package leetcodearrays;

import java.util.*;

/**
 * ========================================================================
 *  LEETCODE ARRAY PROBLEMS — PATTERN 9: STACK-BASED
 * ========================================================================
 */
public class A09_StackBased {

    // ────────────────────────────────────────────────────────────────
    // 1. Largest Rectangle in Histogram (LC #84) | Hard
    // Find the largest rectangular area in a histogram.
    // ────────────────────────────────────────────────────────────────
    public int largestRectangleArea(int[] heights) {
        Deque<Integer> stack = new ArrayDeque<>();
        int maxArea = 0;
        for (int i = 0; i <= heights.length; i++) {
            int h = (i == heights.length) ? 0 : heights[i];
            while (!stack.isEmpty() && h < heights[stack.peek()]) {
                int height = heights[stack.pop()];
                int width = stack.isEmpty() ? i : i - stack.peek() - 1;
                maxArea = Math.max(maxArea, height * width);
            }
            stack.push(i);
        }
        return maxArea;
    }
    // Time: O(n) | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 2. Daily Temperatures (LC #739) | Medium
    // For each day, how many days until a warmer temperature?
    // ────────────────────────────────────────────────────────────────
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] result = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
                int idx = stack.pop();
                result[idx] = i - idx;
            }
            stack.push(i);
        }
        return result;
    }
    // Time: O(n) | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 3. Next Greater Element I (LC #496) | Easy
    // Find next greater element for each element of nums1 in nums2.
    // ────────────────────────────────────────────────────────────────
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Map<Integer, Integer> nextGreater = new HashMap<>();
        Deque<Integer> stack = new ArrayDeque<>();
        for (int num : nums2) {
            while (!stack.isEmpty() && stack.peek() < num) {
                nextGreater.put(stack.pop(), num);
            }
            stack.push(num);
        }
        int[] result = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) {
            result[i] = nextGreater.getOrDefault(nums1[i], -1);
        }
        return result;
    }
    // Time: O(m + n) | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 4. Next Greater Element II (LC #503) | Medium (Circular array)
    // ────────────────────────────────────────────────────────────────
    public int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        Arrays.fill(result, -1);
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < 2 * n; i++) {
            while (!stack.isEmpty() && nums[stack.peek()] < nums[i % n]) {
                result[stack.pop()] = nums[i % n];
            }
            if (i < n) stack.push(i);
        }
        return result;
    }
    // Time: O(n) | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 5. Trapping Rain Water (LC #42) | Hard — Stack approach
    // ────────────────────────────────────────────────────────────────
    public int trapStack(int[] height) {
        Deque<Integer> stack = new ArrayDeque<>();
        int water = 0;
        for (int i = 0; i < height.length; i++) {
            while (!stack.isEmpty() && height[i] > height[stack.peek()]) {
                int bottom = stack.pop();
                if (stack.isEmpty()) break;
                int width = i - stack.peek() - 1;
                int h = Math.min(height[i], height[stack.peek()]) - height[bottom];
                water += width * h;
            }
            stack.push(i);
        }
        return water;
    }
    // Time: O(n) | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 6. Min Stack (LC #155) | Medium
    // Design a stack that supports getMin in O(1).
    // ────────────────────────────────────────────────────────────────
    static class MinStack {
        private Deque<Integer> stack;
        private Deque<Integer> minStack;

        public MinStack() {
            stack = new ArrayDeque<>();
            minStack = new ArrayDeque<>();
        }
        public void push(int val) {
            stack.push(val);
            int min = minStack.isEmpty() ? val : Math.min(val, minStack.peek());
            minStack.push(min);
        }
        public void pop() {
            stack.pop();
            minStack.pop();
        }
        public int top() { return stack.peek(); }
        public int getMin() { return minStack.peek(); }
    }
    // Time: O(1) all ops | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 7. Asteroid Collision (LC #735) | Medium
    // Find state of asteroids after all collisions.
    // ────────────────────────────────────────────────────────────────
    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> stack = new ArrayDeque<>();
        for (int a : asteroids) {
            boolean destroyed = false;
            while (!stack.isEmpty() && a < 0 && stack.peek() > 0) {
                if (stack.peek() < -a) {
                    stack.pop();
                } else if (stack.peek() == -a) {
                    stack.pop();
                    destroyed = true;
                    break;
                } else {
                    destroyed = true;
                    break;
                }
            }
            if (!destroyed) stack.push(a);
        }
        int[] result = new int[stack.size()];
        for (int i = result.length - 1; i >= 0; i--) result[i] = stack.pop();
        return result;
    }
    // Time: O(n) | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 8. Online Stock Span (LC #901) | Medium
    // Find the span of stock's price for each day.
    // ────────────────────────────────────────────────────────────────
    static class StockSpanner {
        Deque<int[]> stack; // [price, span]

        public StockSpanner() { stack = new ArrayDeque<>(); }

        public int next(int price) {
            int span = 1;
            while (!stack.isEmpty() && stack.peek()[0] <= price) {
                span += stack.pop()[1];
            }
            stack.push(new int[]{price, span});
            return span;
        }
    }
    // Time: O(1) amortized | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 9. Sum of Subarray Minimums (LC #907) | Medium
    // Find the sum of min(subarray) for all subarrays.
    // ────────────────────────────────────────────────────────────────
    public int sumSubarrayMins(int[] arr) {
        int MOD = 1_000_000_007;
        int n = arr.length;
        long result = 0;
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i <= n; i++) {
            int val = (i == n) ? 0 : arr[i];
            while (!stack.isEmpty() && arr[stack.peek()] >= val) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                int right = i;
                long count = (long) (mid - left) * (right - mid);
                result = (result + count * arr[mid]) % MOD;
            }
            stack.push(i);
        }
        return (int) result;
    }
    // Time: O(n) | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 10. Sum of Subarray Ranges (LC #2104) | Medium
    // Sum of (max - min) for all subarrays.
    // ────────────────────────────────────────────────────────────────
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long result = 0;
        // Sum of subarray maximums - Sum of subarray minimums
        result += sumSubarrayMaxOrMin(nums, n, true);
        result -= sumSubarrayMaxOrMin(nums, n, false);
        return result;
    }
    private long sumSubarrayMaxOrMin(int[] nums, int n, boolean isMax) {
        long sum = 0;
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && shouldPop(nums, stack.peek(), i, n, isMax)) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                sum += (long) nums[mid] * (mid - left) * (i - mid);
            }
            stack.push(i);
        }
        return sum;
    }
    private boolean shouldPop(int[] nums, int top, int i, int n, boolean isMax) {
        int curr = (i == n) ? (isMax ? Integer.MAX_VALUE : Integer.MIN_VALUE) : nums[i];
        return isMax ? nums[top] <= curr : nums[top] >= curr;
    }
    // Time: O(n) | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 11. Remove K Digits (LC #402) | Medium
    // Remove k digits to make the smallest number.
    // ────────────────────────────────────────────────────────────────
    public String removeKdigits(String num, int k) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : num.toCharArray()) {
            while (k > 0 && !stack.isEmpty() && stack.peek() > c) {
                stack.pop();
                k--;
            }
            stack.push(c);
        }
        while (k > 0) { stack.pop(); k--; }
        StringBuilder sb = new StringBuilder();
        while (!stack.isEmpty()) sb.append(stack.pollLast());
        // Remove leading zeros
        while (sb.length() > 0 && sb.charAt(0) == '0') sb.deleteCharAt(0);
        return sb.length() == 0 ? "0" : sb.toString();
    }
    // Time: O(n) | Space: O(n)
}
