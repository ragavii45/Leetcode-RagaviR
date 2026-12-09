// Last updated: 09/12/2026, 14:08:48
1class Solution {
2    public int findKthLargest(int[] nums, int k) {
3        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
4        for(int ele: nums)
5          pq.add(ele);
6        for(int i=0;i<k-1;i++)
7          pq.poll();
8        return pq.poll();
9    }
10}