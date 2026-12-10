// Last updated: 10/12/2026, 20:37:23
1class Solution {
2    public int fib(int n) {
3        if(n==0 || n==1)
4        return n;
5        int n1=0;
6        int n2=1;
7        int n3=0;
8        for(int i=2;i<=n;i++){
9            n3=n1+n2;
10            n1=n2;
11            n2=n3;
12        }
13        return n3;
14    }
15}