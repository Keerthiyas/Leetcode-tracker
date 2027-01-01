// Last updated: 1/1/2027, 10:23:28 PM
1class Solution {
2    public List<List<Integer>> findWinners(int[][] matches) {
3        HashMap <Integer,Integer> lose = new HashMap<>();
4        HashSet <Integer> player = new HashSet<>();
5        for(int[] s1 : matches){
6            int winner = s1[0];
7            int loser = s1[1];
8            player.add(winner);
9            player.add(loser);
10            lose.put(loser,lose.getOrDefault(loser,0)+1);
11        }
12        List<Integer> zeroLoss = new ArrayList<>();
13        List<Integer> oneLoss = new ArrayList<>();
14        for(int p:player){
15            int l = lose.getOrDefault(p,0);
16            if(l==0){
17                zeroLoss.add(p);
18            }
19            else if(l==1){
20                oneLoss.add(p);
21            }
22
23        }
24        Collections.sort(zeroLoss);
25        Collections.sort(oneLoss);
26        List<List<Integer>> result = new ArrayList<>();
27
28        result.add(zeroLoss);
29        result.add(oneLoss);
30
31        return result;
32        
33    }
34}