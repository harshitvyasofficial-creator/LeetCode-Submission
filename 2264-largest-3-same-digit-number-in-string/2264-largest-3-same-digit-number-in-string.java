class Solution {
    public String largestGoodInteger(String s) {
        String ans = "";
        int max = -1;
        for(int i = 0; i < s.length()-2; i++){
            if(s.charAt(i) == s.charAt(i+1) && s.charAt(i+1) == s.charAt(i+2)){
                if((int)(s.charAt(i)-'0') > max){
                    max = (int)(s.charAt(i)-'0');
                    ans = s.charAt(i) + "" + s.charAt(i+1) + "" + s.charAt(i+2);
                }
            }
        }

        return ans;
    }
}