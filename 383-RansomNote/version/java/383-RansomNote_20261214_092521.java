// Last updated: 14/12/2026, 09:25:21
1class Solution {
2    public boolean canConstruct(String r, String m) {
3        HashMap<Character,Integer> ma = new HashMap<>();
4        for(int i=0;i<m.length();i++){
5            char ch=m.charAt(i);
6            ma.put(ch,ma.getOrDefault(ch,0)+1);
7        }
8        for(int i=0;i<r.length();i++){
9            char ch = r.charAt(i);
10            if(ma.getOrDefault(ch,0)==0)
11              return false;
12            ma.put(ch,ma.get(ch)-1);
13        }
14        return true;
15    }
16}