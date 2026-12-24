// Last updated: 24/12/2026, 13:57:24
1class Solution {
2    public int compress(char[] chars) {
3        int index=0;
4        int i=0;
5        while(i<chars.length){
6            char ch=chars[i];
7            int count=0;
8        while(i<chars.length&&chars[i]==ch){
9            count++;
10            i++;
11        }
12        chars[index]=ch;
13        index++;
14        if(count>1){
15        String s=String.valueOf(count);
16        for(int j=0;j<s.length();j++){
17            chars[index]=s.charAt(j);
18            index++;
19        }
20        }
21        }
22        return index;
23    }
24}