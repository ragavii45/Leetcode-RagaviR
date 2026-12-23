// Last updated: 23/12/2026, 20:49:57
1class Solution {
2    public int removeDuplicates(int[] nums) {
3        if(nums.length==0)
4        return 0;
5        int j=0;
6        for(int i=0;i<nums.length;i++){
7            if(nums[i]!=nums[j]){
8                j++;
9                nums[j]=nums[i];
10            }
11        }
12        return j+1;
13    }
14}