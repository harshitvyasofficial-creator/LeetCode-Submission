class Solution {
    public int countConsistentStrings(String allowed, String[] words) {
        int c = 0;
        for(int i = 0; i < words.length; i++){
            boolean x = true;
            for(int j = 0; j < words[i].length(); j++){
                if(!isHave(words[i].charAt(j), allowed)){
                    x = false;
                    break;
                }
            }
            if(x) c++;
        }

        return c;
    }
    
    public boolean isHave(char c, String allowed) {
        return allowed.indexOf(c) != -1;
    }
}