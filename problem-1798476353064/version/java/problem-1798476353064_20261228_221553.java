// Last updated: 28/12/2026, 22:15:53
1import java.util.Arrays;
2
3class Solution {
4    public boolean checkEqualPartitions(int[] nums, long target) {
5
6        Arrays.sort(nums);
7
8        int n = nums.length;
9
10        for (int mask = 1; mask < (1 << n) - 1; mask++) {
11
12            long product = 1;
13            long remaining = 1;
14
15            for (int i = 0; i < n; i++) {
16                if ((mask & (1 << i)) != 0) {
17                    product *= nums[i];
18                } else {
19                    remaining *= nums[i];
20                }
21            }
22
23            if (product == target && remaining == target) {
24                return true;
25            }
26        }
27
28        return false;
29    }
30}