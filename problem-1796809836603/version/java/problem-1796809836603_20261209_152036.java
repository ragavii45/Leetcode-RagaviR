// Last updated: 09/12/2026, 15:20:36
1class Solution {
2    public int[] productExceptSelf(int[] nums) {
3          int a[]=new int[nums.length];
4          int p=1;
5          for(int i=0;i<nums.length;i++){
6               a[i]=p;
7               p=p*nums[i];
8          }
9          int s=1;
10          for(int i=nums.length-1;i>=0;i--){
11            a[i]=a[i]*s;
12            s=s*nums[i];
13          }
14        return a;
15    }
16}