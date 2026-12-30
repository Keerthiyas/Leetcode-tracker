// Last updated: 12/30/2026, 3:49:36 PM
1class Solution {
2    public List<String> fizzBuzz(int n) {
3        List<String> s1= new ArrayList<>();
4        for(int i =1;i<=n;i++){
5            if(i%3==0 && i%5 == 0){
6                s1.add("FizzBuzz");
7            }
8            else if (i%3==0){
9                s1.add("Fizz");
10            }
11            else if(i%5==0){
12                s1.add("Buzz");
13            }
14            else{
15                s1.add(Integer.toString(i));
16            }
17        }
18        return s1;
19        
20    }
21}