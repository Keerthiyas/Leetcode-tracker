// Last updated: 12/30/2026, 3:42:44 PM
1class Solution {
2    public boolean isPalindrome(int x) {
3        if(x<0){
4            return false;
5        }
6       String s = Integer.toString(x);
7       int left = 0;
8       int right = s.length()-1;
9       while(left<right){
10        if(s.charAt(left)!=s.charAt(right)){
11            return false;
12        }
13        left++;
14        right--;
15       }
16       return true;
17        
18    }
19}