// Last updated: 23/12/2026, 14:47:45
1class Solution {
2    public List<Integer> findSubstring(String s, String[] words) {
3        List<Integer> ans = new ArrayList<>();
4        if (words.length == 0) return ans;
5        int len = words[0].length();
6        int total = len * words.length;
7        if (s.length() < total) return ans;
8        HashMap<String,Integer> map = new HashMap<>();
9        for (String w : words) {
10            map.put(w, map.getOrDefault(w, 0) + 1);
11        }
12        for (int start = 0; start < len; start++) {
13            int left = start, right = start, count = 0;
14            HashMap<String,Integer> temp = new HashMap<>();
15            while (right + len <= s.length()) {
16                String word = s.substring(right, right + len);
17                right += len;
18                if (!map.containsKey(word)) {
19                    temp.clear();
20                    count = 0;
21                    left = right;
22                } else {
23                    temp.put(word, temp.getOrDefault(word, 0) + 1);
24                    count++;
25
26                    while (temp.get(word) > map.get(word)) {
27                        String remove = s.substring(left, left + len);
28                        temp.put(remove, temp.get(remove) - 1);
29                        left += len;
30                        count--;
31                    }
32
33                    if (count == words.length) {
34                        ans.add(left);
35                    }
36                }
37            }
38        }
39        return ans;
40    }
41}