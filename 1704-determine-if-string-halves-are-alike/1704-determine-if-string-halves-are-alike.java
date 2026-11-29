class Solution {
    public boolean halvesAreAlike(String s) {
        int l = 0;
        int m = s.length()/2;

        int vl = 0;
        int vr = 0;
        for(int i = 0; i < s.length()/2; i++){
            if(s.charAt(l) == 'a' || s.charAt(l) == 'e' || s.charAt(l) == 'i' ||s.charAt(l) == 'o'||s.charAt(l) == 'u'||s.charAt(l) == 'A'||s.charAt(l) == 'E'||s.charAt(l) == 'I'||s.charAt(l) == 'O'||s.charAt(l) == 'U'){
                vl++;
            }

            if(s.charAt(m) == 'a' || s.charAt(m) == 'e' || s.charAt(m) == 'i' ||s.charAt(m) == 'o'||s.charAt(m) == 'u'||s.charAt(m) == 'A'||s.charAt(m) == 'E'||s.charAt(m) == 'I'||s.charAt(m) == 'O'||s.charAt(m) == 'U'){
                vr++;
            }

            l++;
            m++;
        }

        if(vr == vl) return true;
        return false;
    }
}