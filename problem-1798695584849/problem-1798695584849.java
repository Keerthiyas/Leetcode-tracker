// Last updated: 12/31/2026, 11:09:44 AM
1class Solution {
2    public int addDigits(int num) {
3        while(num>9){
4        int sum = 0 ;
5        
6        while(num!=0){
7            sum += num%10;
8            num = num/10;
9        }
10        num = sum;
11        }
12        return num;
13
14    }
15}