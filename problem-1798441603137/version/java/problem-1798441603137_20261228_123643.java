// Last updated: 28/12/2026, 12:36:43
1class Solution {
2    public int arraySign(int[] nums) {
3        int count = 0;
4        for(int i = 0; i < nums.length; i++){
5            if(nums[i] == 0){
6                return 0;
7            }
8            if(nums[i] < 0){
9                count++;
10            }
11        }
12        if(count % 2 == 0){
13            return 1;
14        } else {
15            return -1;
16        }
17    }
18}