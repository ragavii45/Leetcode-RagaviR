// Last updated: 14/12/2026, 11:34:44
1class Solution {
2    public String longestCommonPrefix(String[] st) {
3       String s=st[0];
4        for(int i=1;i<st.length;i++){
5           while(!st[i].startsWith(s)){
6            s=s.substring(0,s.length()-1);
7            if(s.length()==0)
8               return "";
9           }
10        }
11      return s;
12    }
13}