// Last updated: 09/12/2026, 22:25:23
1class Solution {
2    public int pivotIndex(int[] nums) {
3        int t=0;
4        int l=0;
5        for(int i=0;i<nums.length;i++){
6            t+=nums[i];
7        }
8        for(int i=0;i<nums.length;i++){
9            int r = t-l-nums[i];
10            if(l==r)
11            return i;
12            else
13            l+=nums[i];
14        }
15        return -1;
16    }
17}