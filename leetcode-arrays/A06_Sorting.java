package leetcodearrays;

import java.util.*;

/**
 * ========================================================================
 *  LEETCODE ARRAY PROBLEMS — PATTERN 6: SORTING
 * ========================================================================
 */
public class A06_Sorting {

    // ────────────────────────────────────────────────────────────────
    // 1. Merge Sorted Array (LC #88) | Easy
    // Merge nums2 into nums1 (nums1 has enough space).
    // ────────────────────────────────────────────────────────────────
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1, j = n - 1, k = m + n - 1;
        while (i >= 0 && j >= 0) {
            if (nums1[i] > nums2[j]) nums1[k--] = nums1[i--];
            else nums1[k--] = nums2[j--];
        }
        while (j >= 0) nums1[k--] = nums2[j--];
    }
    // Time: O(m + n) | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 2. Sort an Array (LC #912) | Medium — Merge Sort
    // ────────────────────────────────────────────────────────────────
    public int[] sortArray(int[] nums) {
        mergeSort(nums, 0, nums.length - 1);
        return nums;
    }
    private void mergeSort(int[] nums, int left, int right) {
        if (left >= right) return;
        int mid = left + (right - left) / 2;
        mergeSort(nums, left, mid);
        mergeSort(nums, mid + 1, right);
        mergeParts(nums, left, mid, right);
    }
    private void mergeParts(int[] nums, int left, int mid, int right) {
        int[] temp = new int[right - left + 1];
        int i = left, j = mid + 1, k = 0;
        while (i <= mid && j <= right) {
            if (nums[i] <= nums[j]) temp[k++] = nums[i++];
            else temp[k++] = nums[j++];
        }
        while (i <= mid) temp[k++] = nums[i++];
        while (j <= right) temp[k++] = nums[j++];
        System.arraycopy(temp, 0, nums, left, temp.length);
    }
    // Time: O(n log n) | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 3. Kth Largest Element in an Array (LC #215) | Medium
    // Find kth largest element. Quickselect approach.
    // ────────────────────────────────────────────────────────────────
    public int findKthLargest(int[] nums, int k) {
        int target = nums.length - k;
        return quickSelect(nums, 0, nums.length - 1, target);
    }
    private int quickSelect(int[] nums, int left, int right, int k) {
        int pivot = nums[right], store = left;
        for (int i = left; i < right; i++) {
            if (nums[i] <= pivot) {
                swap(nums, i, store);
                store++;
            }
        }
        swap(nums, store, right);
        if (store == k) return nums[store];
        else if (store < k) return quickSelect(nums, store + 1, right, k);
        else return quickSelect(nums, left, store - 1, k);
    }
    private void swap(int[] nums, int i, int j) {
        int temp = nums[i]; nums[i] = nums[j]; nums[j] = temp;
    }
    // Time: O(n) average, O(n²) worst | Space: O(1)


    // ────────────────────────────────────────────────────────────────
    // 4. Largest Number (LC #179) | Medium
    // Arrange numbers to form the largest number.
    // ────────────────────────────────────────────────────────────────
    public String largestNumber(int[] nums) {
        String[] strs = new String[nums.length];
        for (int i = 0; i < nums.length; i++) strs[i] = String.valueOf(nums[i]);
        Arrays.sort(strs, (a, b) -> (b + a).compareTo(a + b));
        if (strs[0].equals("0")) return "0";
        StringBuilder sb = new StringBuilder();
        for (String s : strs) sb.append(s);
        return sb.toString();
    }
    // Time: O(n log n) | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 5. Maximum Gap (LC #164) | Medium
    // Find max difference between successive elements in sorted form.
    // ────────────────────────────────────────────────────────────────
    public int maximumGap(int[] nums) {
        if (nums.length < 2) return 0;
        int min = Integer.MAX_VALUE, max = Integer.MIN_VALUE;
        for (int n : nums) { min = Math.min(min, n); max = Math.max(max, n); }
        int bucketSize = Math.max(1, (max - min) / (nums.length - 1));
        int bucketCount = (max - min) / bucketSize + 1;
        int[] bucketMin = new int[bucketCount];
        int[] bucketMax = new int[bucketCount];
        Arrays.fill(bucketMin, Integer.MAX_VALUE);
        Arrays.fill(bucketMax, Integer.MIN_VALUE);
        for (int n : nums) {
            int idx = (n - min) / bucketSize;
            bucketMin[idx] = Math.min(bucketMin[idx], n);
            bucketMax[idx] = Math.max(bucketMax[idx], n);
        }
        int maxGap = 0, prevMax = min;
        for (int i = 0; i < bucketCount; i++) {
            if (bucketMin[i] == Integer.MAX_VALUE) continue;
            maxGap = Math.max(maxGap, bucketMin[i] - prevMax);
            prevMax = bucketMax[i];
        }
        return maxGap;
    }
    // Time: O(n) | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 6. H-Index (LC #274) | Medium
    // Find researcher's h-index.
    // ────────────────────────────────────────────────────────────────
    public int hIndex(int[] citations) {
        int n = citations.length;
        int[] buckets = new int[n + 1];
        for (int c : citations) buckets[Math.min(c, n)]++;
        int total = 0;
        for (int i = n; i >= 0; i--) {
            total += buckets[i];
            if (total >= i) return i;
        }
        return 0;
    }
    // Time: O(n) | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 7. Wiggle Sort II (LC #324) | Medium
    // Reorder nums so nums[0] < nums[1] > nums[2] < nums[3]...
    // ────────────────────────────────────────────────────────────────
    public void wiggleSort(int[] nums) {
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        int n = nums.length;
        int mid = (n - 1) / 2, end = n - 1;
        for (int i = 0; i < n; i++) {
            nums[i] = (i % 2 == 0) ? sorted[mid--] : sorted[end--];
        }
    }
    // Time: O(n log n) | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 8. Sort Characters By Frequency (LC #451) | Medium
    // Sort string characters by frequency.
    // ────────────────────────────────────────────────────────────────
    public String frequencySort(String s) {
        Map<Character, Integer> count = new HashMap<>();
        for (char c : s.toCharArray()) count.merge(c, 1, Integer::sum);
        PriorityQueue<Map.Entry<Character, Integer>> pq =
                new PriorityQueue<>((a, b) -> b.getValue() - a.getValue());
        pq.addAll(count.entrySet());
        StringBuilder sb = new StringBuilder();
        while (!pq.isEmpty()) {
            var entry = pq.poll();
            for (int i = 0; i < entry.getValue(); i++) sb.append(entry.getKey());
        }
        return sb.toString();
    }
    // Time: O(n log n) | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 9. Relative Sort Array (LC #1122) | Easy
    // Sort arr1 so items in arr2 come first (in arr2's order).
    // ────────────────────────────────────────────────────────────────
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        Map<Integer, Integer> order = new HashMap<>();
        for (int i = 0; i < arr2.length; i++) order.put(arr2[i], i);
        return Arrays.stream(arr1).boxed()
                .sorted((a, b) -> {
                    if (order.containsKey(a) && order.containsKey(b))
                        return order.get(a) - order.get(b);
                    if (order.containsKey(a)) return -1;
                    if (order.containsKey(b)) return 1;
                    return a - b;
                }).mapToInt(Integer::intValue).toArray();
    }
    // Time: O(n log n) | Space: O(n)


    // ────────────────────────────────────────────────────────────────
    // 10. Count of Smaller Numbers After Self (LC #315) | Hard
    // For each nums[i], count elements to its right that are smaller.
    // Uses modified merge sort.
    // ────────────────────────────────────────────────────────────────
    private int[] counts315;
    private int[][] indexed; // [value, original_index]

    public List<Integer> countSmaller(int[] nums) {
        int n = nums.length;
        counts315 = new int[n];
        indexed = new int[n][2];
        for (int i = 0; i < n; i++) indexed[i] = new int[]{nums[i], i};
        mergeSortCount(0, n - 1);
        List<Integer> result = new ArrayList<>();
        for (int c : counts315) result.add(c);
        return result;
    }
    private void mergeSortCount(int left, int right) {
        if (left >= right) return;
        int mid = left + (right - left) / 2;
        mergeSortCount(left, mid);
        mergeSortCount(mid + 1, right);
        int[][] temp = new int[right - left + 1][2];
        int i = left, j = mid + 1, k = 0;
        while (i <= mid && j <= right) {
            if (indexed[i][0] <= indexed[j][0]) {
                counts315[indexed[i][1]] += j - mid - 1;
                temp[k++] = indexed[i++];
            } else {
                temp[k++] = indexed[j++];
            }
        }
        while (i <= mid) {
            counts315[indexed[i][1]] += j - mid - 1;
            temp[k++] = indexed[i++];
        }
        while (j <= right) temp[k++] = indexed[j++];
        System.arraycopy(temp, 0, indexed, left, temp.length);
    }
    // Time: O(n log n) | Space: O(n)
}
