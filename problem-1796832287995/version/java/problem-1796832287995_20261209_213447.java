// Last updated: 09/12/2026, 21:34:47
1class Solution {
2    public int search(int[] nums, int t) {
3       int l=0;
4       int r=nums.length-1;
5       int res =-1;
6       while(l<=r){
7        int m = l+(r-l)/2;
8        if(nums[m]==t)
9          return m;
10        else if(nums[l]<=nums[m]){
11            if(nums[l]<=t && t<nums[m])
12                r=m-1;
13            else
14               l=m+1;
15        }
16        else{
17            if(nums[m]<t && t<=nums[r])
18              l=m+1;
19            else
20              r=m-1;
21        }
22    }
23    return res;
24    }
25}