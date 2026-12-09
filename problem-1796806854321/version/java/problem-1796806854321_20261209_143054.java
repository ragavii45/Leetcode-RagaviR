// Last updated: 09/12/2026, 14:30:54
1// class Solution {
2//     public int findDuplicate(int[] nums) {
3//         int res=0;
4//     for(int i=0;i<nums.length;i++){
5//         int c=0;
6//         for(int j=0;j<nums.length;j++){
7//             if(nums[i]==nums[j])
8//             c++;
9//         }
10//         if(c>1)
11//         res=nums[i];
12//     }
13//     return res;
14//     }
15// }
16class Solution {
17    public int findDuplicate(int[] nums) {
18
19        int a[] = new int[nums.length];
20
21        for(int i = 0; i < nums.length; i++) {
22
23            if(a[nums[i]] == 1) {
24                return nums[i];
25            }
26
27            a[nums[i]] = 1;
28        }
29
30        return -1;
31    }
32}