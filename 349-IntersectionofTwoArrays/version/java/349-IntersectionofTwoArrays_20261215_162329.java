// Last updated: 15/12/2026, 16:23:29
1import java.util.*;
2
3class Solution {
4    public int[] intersection(int[] n, int[] m) {
5        int a[]=new int[n.length];
6        int x=0;
7    for(int i=0;i<n.length;i++){
8        boolean f = false;
9        for(int j=0;j<m.length;j++){
10            if(n[i]==m[j]){
11            f=true;
12            break;
13            }
14        }
15        boolean d=false;
16        for(int k=0;k<i;k++){
17            if(n[i]==n[k]){
18                d=true;
19                break;
20            }
21        }
22        if(f && !d){
23        a[x]=n[i];
24        x++;
25        }
26}
27return Arrays.copyOf(a,x);
28    }
29}