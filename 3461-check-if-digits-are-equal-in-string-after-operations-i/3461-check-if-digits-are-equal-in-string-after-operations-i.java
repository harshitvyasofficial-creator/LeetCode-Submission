class Solution {
    public boolean hasSameDigits(String s) { 
        while(s.length()!=2){
            String a = "";
            for(int i = 0; i < s.length()-1; i++){
                a += ((int)(s.charAt(i))-'0' + (int)(s.charAt(i+1))-'0')%10;
            }
            s = a;
        }

        if(s.charAt(0) == s.charAt(1)) return true;
        return false;

        

    }
}