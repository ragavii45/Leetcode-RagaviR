// Last updated: 24/12/2026, 14:19:31
1class Solution {
2    public String frequencySort(String s) {
3        HashMap<Character,Integer>map=new HashMap<>();
4        for(char ch:s.toCharArray()){
5            map.put(ch,map.getOrDefault(ch,0)+1);
6        }
7        List<Character>list=new ArrayList<>(map.keySet());
8        Collections.sort(list,(a,b)->
9         map.get(b)-map.get(a));
10        StringBuilder ss=new StringBuilder();
11        for(char ch:list){
12            int freq=map.get(ch);
13        for(int i=0;i<freq;i++)
14        ss.append(ch);
15        }
16        return ss.toString();
17    }
18}