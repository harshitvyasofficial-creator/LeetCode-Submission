class Solution {
    public void reverseString(char[] s) {
        rs(s,0);
    }

    public void rs(char[] s, int i){
        if(i == (s.length/2)){
            return;
        }

        char temp = s[i];
        s[i] = s[s.length-1-i];
        s[s.length-1-i] = temp;
        rs(s, i+1);
    }
}