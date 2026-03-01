package leetcodearrays;

import java.util.*;

/**
 * ========================================================================
 *  LEETCODE ARRAY PROBLEMS — PATTERN 11: DYNAMIC PROGRAMMING
 * ========================================================================
 */
public class A11_DynamicProgramming {

    // ────────────────────────────────────────────────────────────────
    // 1. Climbing Stairs (LC #70) | Easy
    // You can climb 1 or 2 steps. How many ways to reach the top?
    // ────────────────────────────────────────────────────────────────
    public int climbStairs(int n) {
        if (n <= 2) return n;
        int prev2 = 1, prev1 = 2;
        for (int i = 3; i <= n; i++) {
            int curr = prev1 + prev2;
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 2. House Robber (LC #198) | Medium
    // Max money you can rob without robbing adjacent houses.
    // ────────────────────────────────────────────────────────────────
    public int rob(int[] nums) {
        int prev2 = 0, prev1 = 0;
        for (int num : nums) {
            int curr = Math.max(prev1, prev2 + num);
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 3. House Robber II (LC #213) | Medium
    // Houses in a circle.
    // ────────────────────────────────────────────────────────────────
    public int robII(int[] nums) {
        if (nums.length == 1) return nums[0];
        return Math.max(robRange(nums, 0, nums.length - 2),
                robRange(nums, 1, nums.length - 1));
    }
    private int robRange(int[] nums, int start, int end) {
        int prev2 = 0, prev1 = 0;
        for (int i = start; i <= end; i++) {
            int curr = Math.max(prev1, prev2 + nums[i]);
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 4. Maximum Product Subarray (LC #152) | Medium
    // Find the contiguous subarray with the largest product.
    // ────────────────────────────────────────────────────────────────
    public int maxProduct(int[] nums) {
        int maxProd = nums[0], minProd = nums[0], result = nums[0];
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] < 0) {
                int temp = maxProd;
                maxProd = minProd;
                minProd = temp;
            }
            maxProd = Math.max(nums[i], maxProd * nums[i]);
            minProd = Math.min(nums[i], minProd * nums[i]);
            result = Math.max(result, maxProd);
        }
        return result;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 5. Coin Change (LC #322) | Medium
    // Min coins to make up an amount.
    // ────────────────────────────────────────────────────────────────
    public int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);
        dp[0] = 0;
        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {
                if (coin <= i) dp[i] = Math.min(dp[i], dp[i - coin] + 1);
            }
        }
        return dp[amount] > amount ? -1 : dp[amount];
    }
    // Time: O(amount * coins) | Space: O(amount)


    // ────────────────────────────────────────────────────────────────
    // 6. Coin Change II (LC #518) | Medium
    // Count number of combinations to make up an amount.
    // ────────────────────────────────────────────────────────────────
    public int change(int amount, int[] coins) {
        int[] dp = new int[amount + 1];
        dp[0] = 1;
        for (int coin : coins) {
            for (int i = coin; i <= amount; i++) {
                dp[i] += dp[i - coin];
            }
        }
        return dp[amount];
    }
    // Time: O(amount * coins) | Space: O(amount)


    // ────────────────────────────────────────────────────────────────
    // 7. Longest Increasing Subsequence (LC #300) | Medium
    // Find length of LIS.
    // ────────────────────────────────────────────────────────────────
    public int lengthOfLIS(int[] nums) {
        List<Integer> tails = new ArrayList<>();
        for (int num : nums) {
            int pos = Collections.binarySearch(tails, num);
            if (pos < 0) pos = -(pos + 1);
            if (pos == tails.size()) tails.add(num);
            else tails.set(pos, num);
        }
        return tails.size();
    }
    // Time: O(n log n) | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 8. Number of Longest Increasing Subsequence (LC #673) | Medium
    // Count number of LIS.
    // ────────────────────────────────────────────────────────────────
    public int findNumberOfLIS(int[] nums) {
        int n = nums.length, maxLen = 0, result = 0;
        int[] lengths = new int[n], counts = new int[n];
        for (int i = 0; i < n; i++) {
            lengths[i] = 1;
            counts[i] = 1;
            for (int j = 0; j < i; j++) {
                if (nums[j] < nums[i]) {
                    if (lengths[j] + 1 > lengths[i]) {
                        lengths[i] = lengths[j] + 1;
                        counts[i] = counts[j];
                    } else if (lengths[j] + 1 == lengths[i]) {
                        counts[i] += counts[j];
                    }
                }
            }
            maxLen = Math.max(maxLen, lengths[i]);
        }
        for (int i = 0; i < n; i++) {
            if (lengths[i] == maxLen) result += counts[i];
        }
        return result;
    }
    // Time: O(n²) | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 9. Partition Equal Subset Sum (LC #416) | Medium
    // Can you partition array into two subsets with equal sum?
    // ────────────────────────────────────────────────────────────────
    public boolean canPartition(int[] nums) {
        int total = 0;
        for (int num : nums) total += num;
        if (total % 2 != 0) return false;
        int target = total / 2;
        boolean[] dp = new boolean[target + 1];
        dp[0] = true;
        for (int num : nums) {
            for (int j = target; j >= num; j--) {
                dp[j] = dp[j] || dp[j - num];
            }
        }
        return dp[target];
    }
    // Time: O(n * target) | Space: O(target)


    // ────────────────────────────────────────────────────────────────
    // 10. Target Sum (LC #494) | Medium
    // Ways to assign + and - to make sum equal to target.
    // ────────────────────────────────────────────────────────────────
    public int findTargetSumWays(int[] nums, int target) {
        int total = 0;
        for (int num : nums) total += num;
        if ((total + target) % 2 != 0 || Math.abs(target) > total) return 0;
        int sum = (total + target) / 2;
        int[] dp = new int[sum + 1];
        dp[0] = 1;
        for (int num : nums) {
            for (int j = sum; j >= num; j--) {
                dp[j] += dp[j - num];
            }
        }
        return dp[sum];
    }
    // Time: O(n * sum) | Space: O(sum)


    // ────────────────────────────────────────────────────────────────
    // 11. Best Time to Buy and Sell Stock III (LC #123) | Hard
    // At most 2 transactions.
    // ────────────────────────────────────────────────────────────────
    public int maxProfitIII(int[] prices) {
        int buy1 = Integer.MIN_VALUE, sell1 = 0;
        int buy2 = Integer.MIN_VALUE, sell2 = 0;
        for (int price : prices) {
            buy1 = Math.max(buy1, -price);
            sell1 = Math.max(sell1, buy1 + price);
            buy2 = Math.max(buy2, sell1 - price);
            sell2 = Math.max(sell2, buy2 + price);
        }
        return sell2;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 12. Best Time to Buy and Sell Stock IV (LC #188) | Hard
    // At most k transactions.
    // ────────────────────────────────────────────────────────────────
    public int maxProfitIV(int k, int[] prices) {
        int n = prices.length;
        if (k >= n / 2) {
            int profit = 0;
            for (int i = 1; i < n; i++)
                if (prices[i] > prices[i - 1]) profit += prices[i] - prices[i - 1];
            return profit;
        }
        int[] buy = new int[k + 1], sell = new int[k + 1];
        Arrays.fill(buy, Integer.MIN_VALUE);
        for (int price : prices) {
            for (int j = 1; j <= k; j++) {
                buy[j] = Math.max(buy[j], sell[j - 1] - price);
                sell[j] = Math.max(sell[j], buy[j] + price);
            }
        }
        return sell[k];
    }
    // Time: O(n * k) | Space: O(k)


    // ────────────────────────────────────────────────────────────────
    // 13. Best Time to Buy and Sell Stock with Cooldown (LC #309) | Medium
    // After selling you must wait one day.
    // ────────────────────────────────────────────────────────────────
    public int maxProfitCooldown(int[] prices) {
        int sold = 0, held = Integer.MIN_VALUE, rest = 0;
        for (int price : prices) {
            int prevSold = sold;
            sold = held + price;
            held = Math.max(held, rest - price);
            rest = Math.max(rest, prevSold);
        }
        return Math.max(sold, rest);
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 14. Best Time to Buy and Sell Stock with Transaction Fee (LC #714) | Medium
    // ────────────────────────────────────────────────────────────────
    public int maxProfitWithFee(int[] prices, int fee) {
        int cash = 0, hold = -prices[0];
        for (int i = 1; i < prices.length; i++) {
            cash = Math.max(cash, hold + prices[i] - fee);
            hold = Math.max(hold, cash - prices[i]);
        }
        return cash;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 15. Minimum Path Sum (LC #64) | Medium
    // Find min path sum from top-left to bottom-right.
    // ────────────────────────────────────────────────────────────────
    public int minPathSum(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        for (int i = 1; i < m; i++) grid[i][0] += grid[i - 1][0];
        for (int j = 1; j < n; j++) grid[0][j] += grid[0][j - 1];
        for (int i = 1; i < m; i++)
            for (int j = 1; j < n; j++)
                grid[i][j] += Math.min(grid[i - 1][j], grid[i][j - 1]);
        return grid[m - 1][n - 1];
    }
    // Time: O(m*n) | Space: O(1) (modifies input)


    // ────────────────────────────────────────────────────────────────
    // 16. Unique Paths (LC #62) | Medium
    // Count paths from top-left to bottom-right (only right/down).
    // ────────────────────────────────────────────────────────────────
    public int uniquePaths(int m, int n) {
        int[] dp = new int[n];
        Arrays.fill(dp, 1);
        for (int i = 1; i < m; i++)
            for (int j = 1; j < n; j++)
                dp[j] += dp[j - 1];
        return dp[n - 1];
    }
    // Time: O(m*n) | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 17. Unique Paths II (LC #63) | Medium (with obstacles)
    // ────────────────────────────────────────────────────────────────
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int n = obstacleGrid[0].length;
        int[] dp = new int[n];
        dp[0] = 1;
        for (int[] row : obstacleGrid) {
            for (int j = 0; j < n; j++) {
                if (row[j] == 1) dp[j] = 0;
                else if (j > 0) dp[j] += dp[j - 1];
            }
        }
        return dp[n - 1];
    }
    // Time: O(m*n) | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 18. Word Break (LC #139) | Medium
    // Can string be segmented into dictionary words?
    // ────────────────────────────────────────────────────────────────
    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> dict = new HashSet<>(wordDict);
        boolean[] dp = new boolean[s.length() + 1];
        dp[0] = true;
        for (int i = 1; i <= s.length(); i++) {
            for (int j = 0; j < i; j++) {
                if (dp[j] && dict.contains(s.substring(j, i))) {
                    dp[i] = true;
                    break;
                }
            }
        }
        return dp[s.length()];
    }
    // Time: O(n² * k) | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 19. Decode Ways (LC #91) | Medium
    // How many ways to decode a string of digits?
    // ────────────────────────────────────────────────────────────────
    public int numDecodings(String s) {
        int n = s.length();
        int prev2 = 1, prev1 = (s.charAt(0) != '0') ? 1 : 0;
        for (int i = 2; i <= n; i++) {
            int curr = 0;
            int oneDigit = s.charAt(i - 1) - '0';
            int twoDigit = Integer.parseInt(s.substring(i - 2, i));
            if (oneDigit >= 1) curr += prev1;
            if (twoDigit >= 10 && twoDigit <= 26) curr += prev2;
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }
    // Time: O(n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 20. Combination Sum IV (LC #377) | Medium
    // Count combinations that sum to target (order matters).
    // ────────────────────────────────────────────────────────────────
    public int combinationSum4(int[] nums, int target) {
        int[] dp = new int[target + 1];
        dp[0] = 1;
        for (int i = 1; i <= target; i++) {
            for (int num : nums) {
                if (num <= i) dp[i] += dp[i - num];
            }
        }
        return dp[target];
    }
    // Time: O(target * n) | Space: O(target)
}
