// Last updated: 10/12/2026, 11:47:40
1class Solution {
2    public int subarraySum(int[] nums, int k) {
3     int t=0;
4     int arr[]=new int[nums.length];
5     for(int i=0;i<nums.length;i++){
6        int s=0;
7        for(int j=i;j<nums.length;j++){
8            s=s+nums[j];
9             if(s==k){
10             t++;
11            
12             }
13        } 
14        }
15              return t;
16    }
17}