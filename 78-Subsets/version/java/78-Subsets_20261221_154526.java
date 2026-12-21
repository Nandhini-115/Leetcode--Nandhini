// Last updated: 21/12/2026, 15:45:26
1class Solution {
2    public List<List<Integer>> subsets(int[] nums) {
3
4        List<List<Integer>> result = new ArrayList<>();
5
6        result.add(new ArrayList<>());
7
8        for(int num : nums) {
9            int size = result.size();
10
11            for(int i = 0; i < size; i++) {
12                List<Integer> temp = new ArrayList<>(result.get(i));
13
14                temp.add(num);
15
16                result.add(temp);
17            }
18        }
19
20        return result;
21    }
22}