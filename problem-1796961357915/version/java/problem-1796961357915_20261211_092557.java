// Last updated: 11/12/2026, 09:25:57
1class Solution {
2    public int[] twoSum(int[] nums, int t) {
3        for(int i=0;i<nums.length;i++){
4            for(int j=i+1;j<nums.length;j++){
5                if(nums[i]+nums[j]==t)
6                return new int[]{i,j};
7            }
8        }
9        return new int[]{};
10    }
11}