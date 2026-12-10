// Last updated: 10/12/2026, 11:27:12
1class Solution {
2    public int maxSubArray(int[] nums) {
3        int m=Integer.MIN_VALUE;
4        int s=0;
5        for(int i=0;i<nums.length;i++){
6             s=s+nums[i];
7            m=Math.max(s,m);
8             if(s<0)
9             s=0;
10        }
11        return m;
12    }
13}