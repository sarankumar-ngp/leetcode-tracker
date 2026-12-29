// Last updated: 29/12/2026, 09:28:48
1class Solution {
2    public int findMaxConsecutiveOnes(int[] nums) {
3        int count = 0;
4        int max = 0;
5        for(int i = 0; i < nums.length; i++) {
6            if(nums[i] == 1) {
7                count++;
8            }
9            else {
10                count = 0;
11            }
12            if(count > max) {
13                max = count;
14            }
15        }
16        return max;
17    }
18}