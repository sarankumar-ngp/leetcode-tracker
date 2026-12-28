// Last updated: 28/12/2026, 16:08:00
1class Solution {
2    public int maxProduct(int[] nums) { Arrays.sort(nums); return (nums[(nums.length-1)]-1)*(nums[(nums.length-2)]-1);
3    }
4}