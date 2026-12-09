class Solution {
    public List<String> removeAnagrams(String[] words) {
        List<String> res = new ArrayList<>();
        String prev = "";

        for (String w : words) {
            char[] arr = w.toCharArray();
            Arrays.sort(arr);
            String curr = new String(arr);

            if (!curr.equals(prev)) {
                res.add(w);
                prev = curr;
            }
        }

        return res;
    }
}