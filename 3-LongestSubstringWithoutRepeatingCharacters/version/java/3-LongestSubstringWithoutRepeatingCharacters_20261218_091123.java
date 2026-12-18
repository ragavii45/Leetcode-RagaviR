// Last updated: 18/12/2026, 09:11:23
1import java.util.*;
2class Solution {
3    public int lengthOfLongestSubstring(String s) {
4        HashSet<Character> set = new HashSet<>();
5        int i=0;
6        int m=0;
7        for(int j=0;j<s.length();j++){
8            while(set.contains(s.charAt(j))){
9                set.remove(s.charAt(i));
10                i++;
11            }
12            set.add(s.charAt(j));
13            m=Math.max(m,j-i+1);
14        }
15        return m;
16    }
17}