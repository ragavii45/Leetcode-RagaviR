// Last updated: 14/12/2026, 19:22:08
1class Solution {
2    public int romanToInt(String s) {
3        int sum = 0;
4
5        for (int i = 0; i < s.length(); i++) {
6            int c = 0;
7            int n = 0;
8
9            switch (s.charAt(i)) {
10                case 'I': c = 1; break;
11                case 'V': c = 5; break;
12                case 'X': c = 10; break;
13                case 'L': c = 50; break;
14                case 'C': c = 100; break;
15                case 'D': c = 500; break;
16                case 'M': c = 1000; break;
17            }
18
19            if (i + 1 < s.length()) {
20                switch (s.charAt(i + 1)) {
21                    case 'I': n = 1; break;
22                    case 'V': n = 5; break;
23                    case 'X': n = 10; break;
24                    case 'L': n = 50; break;
25                    case 'C': n = 100; break;
26                    case 'D': n = 500; break;
27                    case 'M': n = 1000; break;
28                }
29            }
30
31            if (c < n)
32                sum -= c;
33            else
34                sum += c;
35        }
36
37        return sum;
38    }
39}