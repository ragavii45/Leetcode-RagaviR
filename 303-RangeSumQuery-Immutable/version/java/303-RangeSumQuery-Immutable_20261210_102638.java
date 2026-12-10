// Last updated: 10/12/2026, 10:26:38
1class NumArray {
2
3    int a[];
4    public NumArray(int[] nums) {
5        a=nums;
6
7    }
8
9    public int sumRange(int l, int r) {
10        int s=0;
11        for(int i=l;i<=r;i++)
12        s+=a[i];
13        return s;
14    }
15}