// Last updated: 09/12/2026, 09:47:24
1class Solution {
2    public int search(int[] nums, int target) {
3    int l=0;
4    int r=nums.length-1;
5    while(l<=r){
6        int m =(l+r)/2;
7        if(nums[m]==target)
8            return m;
9        else if(nums[m]<target)
10            l=m+1;
11        else
12            r=m-1;
13    }
14    return -1;
15    }
16    }