// Last updated: 11/12/2026, 11:53:11
1class Solution {
2    public boolean isPalindrome(String s) {
3       s=s.toLowerCase();
4        StringBuilder str=new StringBuilder();
5        for(int i=0;i<s.length();i++){
6            char ch=s.charAt(i);
7            if(Character.isLetterOrDigit(ch))
8            str.append(ch);
9        }
10        String o=str.toString();
11        String r=str.reverse().toString();
12        return o.equals(r);
13    }
14}