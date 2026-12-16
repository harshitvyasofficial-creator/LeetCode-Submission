class Solution {
    public int countAsterisks(String s) {
        StringBuilder sb = new StringBuilder(s);
        int cx = 0;
        int c = 0;
        
        for(int i = 0; i < s.length(); i++) {
            if(s.charAt(i) == '|') {
                cx++;
            }
            else if(s.charAt(i) == '*' && cx % 2 == 0) {
                c++;
            }
        }

        return c;

    }
}