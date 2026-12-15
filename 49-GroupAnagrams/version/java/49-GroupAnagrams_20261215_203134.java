// Last updated: 15/12/2026, 20:31:34
1class Solution {
2    public List<List<String>> groupAnagrams(String[] s) {
3        HashMap<String, List<String>> m = new HashMap<>();
4        for(int i=0;i<s.length;i++){
5            char ch[]=s[i].toCharArray();
6                Arrays.sort(ch);
7                String k = new String(ch);
8                if(!m.containsKey(k)){
9                    m.put(k,new ArrayList<>());
10                }
11                m.get(k).add(s[i]);
12        }
13        return new ArrayList<>(m.values());
14    }
15}