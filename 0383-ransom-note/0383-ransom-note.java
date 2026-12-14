class Solution {
    public boolean canConstruct(String randomNote, String magazine) {
        HashMap<Character, Integer> map1 = new HashMap<>();
        HashMap<Character, Integer> map2 = new HashMap<>();

        for(int i = 0; i < randomNote.length(); i++){
            map1.put(randomNote.charAt(i) , map1.getOrDefault(randomNote.charAt(i), 0)+1);
        }

        for(int i = 0; i < magazine.length(); i++){
            map2.put(magazine.charAt(i), map2.getOrDefault(magazine.charAt(i), 0)+1);
        }
        boolean check = true;
        for(int i = 0; i < randomNote.length(); i++){
            if(map2.get(randomNote.charAt(i)) == null || (map2.get(randomNote.charAt(i)) != null && map1.get(randomNote.charAt(i)) > map2.get(randomNote.charAt(i)))){
                check = false;
            }
        }
        return check;
    }
}