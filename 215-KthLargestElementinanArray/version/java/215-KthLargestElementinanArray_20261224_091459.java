// Last updated: 24/12/2026, 09:14:59
1class Solution {
2    public int findKthLargest(int[] nums, int k) {
3    //    PriorityQueue<Integer> pq = new PriorityQueue<>();
4    //    for(int i=0;i<nums.length;i++){
5    //     pq.add(nums[i]);
6    //     if(pq.size()>k)
7    //     pq.poll();
8    //    }
9    //    return pq.peek();
10    int n = nums.length;
11    Arrays.sort(nums);
12    return nums[n-k];
13    }
14}