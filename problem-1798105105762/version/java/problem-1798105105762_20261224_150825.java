// Last updated: 24/12/2026, 15:08:25
1class Solution {
2    public List<Integer> findAnagrams(String s, String p) {
3        List<Integer> ans=new ArrayList<>();
4        int pl=p.length();
5        if (s.length() < pl)
6            return ans;
7        HashMap<Character,Integer>map=new HashMap<>();
8         HashMap<Character,Integer>w=new HashMap<>();//w-window
9        for(char ch:p.toCharArray())
10        map.put(ch,map.getOrDefault(ch,0)+1);
11        for(int i=0;i<pl;i++){
12            char ch=s.charAt(i);
13            w.put(ch,w.getOrDefault(ch, 0) + 1);
14        }
15        for(int i=0;i<=s.length()-pl;i++){
16             if(map.equals(w))
17             ans.add(i);
18             if(i+pl<s.length()){
19                char re=s.charAt(i);
20                char add=s.charAt(i+pl);
21             w.put(re,w.get(re)-1);
22             if(w.get(re)==0)
23             w.remove(re);
24             w.put(add,w.getOrDefault(add,0)+1);
25             }
26        }
27    return ans;
28          
29            }
30    
31}