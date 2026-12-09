// Last updated: 09/12/2026, 23:30:31
1class Solution {
2    public int sumOddLengthSubarrays(int[] arr) {
3        int t=0;
4        for(int i=0;i<arr.length;i++){
5            for(int j=i;j<arr.length;j++){
6                int l=j-i+1;
7                if(l%2==1){
8                  int s=0;
9                  for(int k=i;k<=j;k++){
10                    s+=arr[k];
11                  }
12                t+=s;
13            }
14        }
15    }
16    return t;
17}
18}