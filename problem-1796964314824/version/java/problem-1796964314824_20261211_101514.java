// Last updated: 11/12/2026, 10:15:14
1class Solution {
2    public double myPow(double x, int n) {
3    //     long N = n;  
4    //     if (N < 0) {
5    //         x = 1 / x;
6    //         N = -N;
7    //     }
8    //     double result = 1.0;
9    //     double currentProduct = x;
10    //     while (N > 0) {
11    //         if (N % 2 == 1) {
12    //             result *= currentProduct;
13    //         }
14    //         currentProduct *= currentProduct;
15    //         N /= 2;
16    //     }
17        
18    //     return result;
19    // }
20    // public static void main(String[] args) {
21    //     Solution sol = new Solution();
22    //     System.out.println(sol.myPow(2.0, 10));
23    //     System.out.println(sol.myPow(2.1, 3));    
24    //     System.out.println(sol.myPow(2.0, -2));  
25
26
27    long p=n;
28    if(p<0){
29        p=-p;
30    } 
31    double a=1.0;
32    while(p>0){
33        if(p%2==1)
34        a*=x;
35        x*=x;
36        p/=2;
37    }
38    if(n<0)
39    return 1.0/a;
40    return a;
41
42    }
43}
44