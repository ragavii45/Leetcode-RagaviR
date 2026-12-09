// Last updated: 09/12/2026, 21:16:19
1class Solution {
2    public int findMin(int[] nums) {
3        int m =nums[0];
4        for(int i=0;i<nums.length;i++){
5            if(nums[i]<m)
6             m=nums[i];
7        }
8        return m;
9    }
10}