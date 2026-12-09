// Last updated: 09/12/2026, 21:46:14
1class Solution {
2    public int[] searchRange(int[] nums, int t) {
3        int f=-1;
4        int la=-1;
5        int l=0;
6        int r=nums.length-1;
7        while(l<=r){
8            int m=l+(r-l)/2;
9            if(nums[m]==t){
10                f = m;
11                r=m-1;
12            }
13            else if(nums[m]<t)
14              l=m+1;
15            else
16             r=m-1;
17        }
18         l=0;
19         r=nums.length-1;
20        while(l<=r){
21            int m = l+(r-l)/2;
22            if(nums[m]==t){
23                la=m;
24                l=m+1;
25            }
26            else if(nums[m]<t)
27              l=m+1;
28            else
29              r=m-1;
30        }
31        return new int[]{f,la};
32    }
33}