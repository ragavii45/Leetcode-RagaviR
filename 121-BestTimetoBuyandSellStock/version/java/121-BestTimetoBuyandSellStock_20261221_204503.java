// Last updated: 21/12/2026, 20:45:03
1class Solution {
2    public int maxProfit(int[] pr) {
3        int m=pr[0];
4        int pf=0;
5        for(int i=1;i<pr.length;i++){
6            if(pr[i]<m)
7            m=pr[i];
8            int p=pr[i]-m;
9            if(p>pf)
10            pf=p;
11        }
12        return pf;
13
14    }
15}