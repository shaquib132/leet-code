class Solution {
    
    int[] p;
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        p = new int[n];
        for (int i = 0; i < n; i++) p[i] = i;

        for (List<Integer> pair : pairs) {
            p[find(pair.get(0))] = find(pair.get(1));
        }

        Map<Integer, PriorityQueue<Character>> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            map.computeIfAbsent(find(i), k -> new PriorityQueue<>()).add(s.charAt(i));
        }

        char[] ans = new char[n];
        for (int i = 0; i < n; i++) {
            ans[i] = map.get(find(i)).poll();
        }
        return new String(ans);
    }

    int find(int x) {
        return p[x] == x ? x : (p[x] = find(p[x]));
    }
}