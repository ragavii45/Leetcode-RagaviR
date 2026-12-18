// Last updated: 18/12/2026, 10:23:24
1class Solution {
2    public String reverseWords(String s) {
3        String[] w = s.trim().split("\\s+");
4        StringBuilder r = new StringBuilder();
5        for(int i=w.length-1;i>=0;i--){
6            r.append(w[i]);
7            if(i!=0)
8            r.append(" ");
9        }
10        return r.toString();
11    }
12}