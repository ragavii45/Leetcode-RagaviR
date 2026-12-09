// Last updated: 09/12/2026, 22:04:35
1class Solution {
2    public int[] runningSum(int[] nums) {
3        int s = 0;
4        for (int i = 0; i < nums.length; i++) {
5            s = s + nums[i];
6            nums[i]=s;
7        }
8        return nums;
9    }
10}