class Solution {
    public int numOfStrings(String[] p, String word) {
        int c = 0;

        for(int i = 0; i < p.length; i++){
            if(p[i].length() > word.length()) continue;

            if(word.contains(p[i])){
                c++;
            }
        }

        return c;
    }
}