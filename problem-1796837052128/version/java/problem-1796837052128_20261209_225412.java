// Last updated: 09/12/2026, 22:54:12
1class Solution {
2    public int minStartValue(int[] nums) {
3        int s=0;
4        int m=0;
5        for(int i=0;i<nums.length;i++){
6            s+=nums[i];
7            m=Math.min(m,s);
8        }
9        return 1-m;
10    }
11}