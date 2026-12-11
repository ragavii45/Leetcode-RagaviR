// Last updated: 11/12/2026, 11:56:59
1class Solution {
2    public boolean isAnagram(String s, String t) {
3        if (s.length() != t.length()) return false;
4        
5        char[] sArr = s.toCharArray();
6        char[] tArr = t.toCharArray();
7        
8        Arrays.sort(sArr);
9        Arrays.sort(tArr);
10        
11        return Arrays.equals(sArr,tArr);
12}
13}