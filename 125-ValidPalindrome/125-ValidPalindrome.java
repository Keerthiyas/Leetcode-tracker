// Last updated: 12/6/2026, 11:29:39 AM
1class Solution {
2    public boolean isPalindrome(String s) {
3        int left = 0;
4        int right = s.length()-1;
5        while(left<right){
6            if(!Character.isLetterOrDigit(s.charAt(left))){
7                left++;
8            }
9            else if(!Character.isLetterOrDigit(s.charAt(right))){
10                right--;
11            }
12            else{
13                                if (Character.toLowerCase(s.charAt(left)) !=
14                    Character.toLowerCase(s.charAt(right))) {
15                    return false;
16                }
17                left++;
18                right--;
19
20            }
21        }
22        return true;
23    }
24}