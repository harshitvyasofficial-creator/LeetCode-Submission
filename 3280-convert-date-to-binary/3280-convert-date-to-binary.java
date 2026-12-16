class Solution {
    public String convertDateToBinary(String d) {
        String[] s = d.split("-");
        String ans = "";

        for(int i  = 0; i < s.length; i++){
            int x = Integer.parseInt(s[i]);
            ans += Integer.toBinaryString(x);
            if(i != s.length-1){
                ans += "-";
            }
        }

        return ans;
    }
}