// Last updated: 11/12/2026, 09:16:51
1class Solution {
2    public int singleNumber(int[] nums) {
3        int i;
4        int x=0;
5        for(i=0;i<nums.length;i++)
6            x^=nums[i];
7            return x;
8    }
9}