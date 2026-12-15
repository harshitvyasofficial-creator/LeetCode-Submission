class Solution {
    public boolean areOccurrencesEqual(String s) {
        HashMap<Character, Integer> map = new HashMap<>();

        for(int i = 0; i < s.length(); i++){
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0)+1);
        }

        boolean allSame = map.values().stream().allMatch(v -> v.equals(map.values().iterator().next()));

        return allSame;
    }
}