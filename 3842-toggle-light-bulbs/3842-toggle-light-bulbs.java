class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> on = new TreeSet<>();

        for (int b : bulbs) {
            if (!on.remove(b)) {
                on.add(b);
            }
        }

        return new ArrayList<>(on);
    }
}