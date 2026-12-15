// Last updated: 15/12/2026, 16:07:08
1class Solution {
2    public int repeatedStringMatch(String a, String b) {
3        String s="";
4        int c=0;
5        while(s.length()<b.length()){
6            s+=a;
7            c++;
8        }
9        if(s.contains(b)){
10            return c;
11        }
12        else{
13            s+=a;
14            c++;
15        }
16        if(s.contains(b)){
17            return c;
18        }
19        else{
20            return -1;
21        }
22        
23    }
24}