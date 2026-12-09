// Last updated: 09/12/2026, 22:41:25
1class Solution {
2    public int largestAltitude(int[] gain) {
3        int s=0;
4        int m=0;
5        for(int i=0;i<gain.length;i++){
6            s+=gain[i];
7            m=Math.max(m,s);
8        }
9        return m;
10    }
11}