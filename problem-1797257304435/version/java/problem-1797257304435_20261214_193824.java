// Last updated: 14/12/2026, 19:38:24
1class Solution {
2    public int longestPalindrome(String s) {
3        int arr[]=new int[128];
4        int c=0;
5        boolean o = false;
6        for(int i=0;i<s.length();i++){
7            arr[s.charAt(i)]++;
8        }
9        for(int i=0;i<128;i++){
10            if(arr[i]%2==0)
11              c+=arr[i];
12            else {
13              c+=arr[i]-1;
14              o=true;
15        }
16        }
17        if(o)
18        c++;
19        return c;
20
21    }
22}