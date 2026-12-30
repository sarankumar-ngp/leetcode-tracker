// Last updated: 30/12/2026, 15:51:23
1import java.util.*;
2
3class Solution {
4    public int thirdMax(int[] nums) {
5
6        Arrays.sort(nums);
7
8        int count = 1;
9        int max = nums[nums.length - 1];
10
11        for (int i = nums.length - 2; i >= 0; i--) {
12
13            if (nums[i] != nums[i + 1]) {
14                count++;
15            }
16
17            if (count == 3) {
18                return nums[i];
19            }
20        }
21
22        return max;
23    }
24}