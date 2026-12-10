// Last updated: 10/12/2026, 09:54:44
1class Solution {
2    public int[] leftRightDifference(int[] nums) {
3        int t=0;
4        for(int i=0;i<nums.length;i++){
5            t+=nums[i];
6        }
7        int l=0;
8        int d=0;
9        int a[]=new int[nums.length];
10        for(int i=0;i<nums.length;i++){
11            int r=t-l-nums[i];
12            d=Math.abs(l-r);
13            a[i]=d;
14            l+=nums[i];
15        }
16        return a;
17    }
18}