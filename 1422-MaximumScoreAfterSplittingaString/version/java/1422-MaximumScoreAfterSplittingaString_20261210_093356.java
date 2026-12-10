// Last updated: 10/12/2026, 09:33:56
1class Solution {
2    public int maxScore(String s) {
3        int t = 0;
4        for (int i = 0; i < s.length(); i++) {
5            if (s.charAt(i) == '1')
6            t++;
7        }
8        int lz = 0;
9        int ro = t;
10        int m = 0;
11        for (int i = 0; i < s.length() - 1; i++) {
12            if (s.charAt(i) == '0')
13                lz++;
14            else
15                ro--;
16            int so = lz + ro;
17            m=Math.max(so,m);
18
19        }
20        return m;
21    }
22}