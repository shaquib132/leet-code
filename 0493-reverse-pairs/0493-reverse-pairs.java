import java.util.Arrays;

class Solution {
    public int reversePairs(int[] nums) {
        return sort(nums, 0, nums.length - 1);
    }

    int sort(int[] nums, int l, int r) {
        if (l >= r) return 0;
        int m = (l + r) / 2;
        int cnt = sort(nums, l, m) + sort(nums, m + 1, r);

        for (int i = l, j = m + 1; i <= m; i++) {
            while (j <= r && nums[i] > 2L * nums[j]) j++;
            cnt += j - (m + 1);
        }

        Arrays.sort(nums, l, r + 1);
        return cnt;
    }
}