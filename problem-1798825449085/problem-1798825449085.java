// Last updated: 1/1/2027, 11:14:09 PM
1class Solution {
2    public boolean checkIfExist(int[] arr) {
3        // HashSet <Integer> s1 = new HashSet<>();
4        // for(int x: arr){
5        //     s1.add(x);
6        // }
7        for(int i = 0;i<arr.length;i++){
8            for(int j = 0;j<arr.length;j++){
9                if (i!=j){
10                   if( arr[i] == 2*arr[j]){
11                        return true;
12                   }
13                }
14            }
15        }
16        return false;
17        
18    }
19}