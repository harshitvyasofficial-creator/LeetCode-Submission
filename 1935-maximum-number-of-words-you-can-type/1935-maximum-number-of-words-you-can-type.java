class Solution {
    public int canBeTypedWords(String text, String brokenLetters) {
        int c = 0;
        String[] s = text.split(" ");
        for(int i = 0; i < s.length; i++){
            boolean b = true;
            for(int j = 0; j < s[i].length(); j++) {
                if(brokenLetters.indexOf(s[i].charAt(j)) != -1) {
                    b = false;
                    break;
                }
            }

            if(b) {
                c++;
            }
        }

        return c;
    }
}