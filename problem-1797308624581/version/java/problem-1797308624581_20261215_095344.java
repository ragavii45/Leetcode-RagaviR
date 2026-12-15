// Last updated: 15/12/2026, 09:53:44
1class Solution {
2    public boolean validPalindrome(String s) {
3        int l=0;
4        int r=s.length()-1;
5        while(l<r){
6            if(s.charAt(l)!=s.charAt(r))
7              return isPal(s,l+1,r) || isPal(s,l,r-1);
8              l++;
9              r--;
10        }
11        return true;
12    }
13    public boolean isPal(String s,int l,int r){
14        while(l<r){
15            if(s.charAt(l)!=s.charAt(r))
16            return false;
17            l++;
18            r--;
19        }
20        return true;
21    }
22}