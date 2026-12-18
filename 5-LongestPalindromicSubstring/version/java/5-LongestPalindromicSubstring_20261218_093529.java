// Last updated: 18/12/2026, 09:35:29
1class Solution {
2
3    public String longestPalindrome(String s) {
4        int m=0;
5        int st =0;
6        for(int i=0;i<s.length();i++){
7            int l=i;
8            int r=i;
9            while(l>=0 && r<s.length() && s.charAt(l)==s.charAt(r)){
10                l--;
11                r++;
12            }
13            int len = r-l-1;
14            while(len>m){
15                m=len;
16                st=l+1;
17
18            }
19            l=i;
20            r=i+1;
21            while(l>=0 && r<s.length() && s.charAt(l)==s.charAt(r)){
22                l--;
23                r++;
24            }
25            len=r-l-1;
26            while(len>m){
27                m=len;
28                st=l+1;
29            }
30        }
31        return s.substring(st,st+m);
32    }
33}