class Solution {
    public String[] sortPeople(String[] n, int[] h) {
        int ans[] = new int[n.length];
        HashMap<Integer, String> map = new HashMap<>();

        for(int i = 0; i < n.length; i++){
            map.put(h[i],n[i]);
        }

        Arrays.sort(h);
        for(int i = 0; i < n.length; i++){
            n[i] = map.get(h[h.length-i-1]);
        }

        return n;
    }
}