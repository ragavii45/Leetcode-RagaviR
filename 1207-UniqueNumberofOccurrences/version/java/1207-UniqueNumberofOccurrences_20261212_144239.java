// Last updated: 12/12/2026, 14:42:39
1class Solution {
2public boolean uniqueOccurrences(int[] arr) {
3    HashMap<Integer,Integer>m=new HashMap<>();
4    HashSet<Integer>s=new HashSet<>();
5    for(int i=0;i<arr.length;i++){
6        m.put(arr[i],m.getOrDefault(arr[i],0)+1);
7    }
8        for(int n : m.values()){
9            if(s.contains(n))
10            return false;
11            s.add(n);
12        }
13        return true;
14    }
15}
16
17
18
19
20
21
22
23
24
25
26
27
28
29
30
31
32
33
34
35
36
37
38
39
40
41
42
43
44
45
46
47
48
49
50// HashMap<Integer, Integer> map = new HashMap<>();
51//         for (int num : arr) {
52//             map.put(num, map.getOrDefault(num, 0) + 1);
53//         }
54//         HashSet<Integer> set = new HashSet<>();
55//         for (int count : map.values()) {
56//             if (set.contains(count)) {
57//                 return false; 
58//             }
59//             set.add(count);
60//         }
61//         return true;