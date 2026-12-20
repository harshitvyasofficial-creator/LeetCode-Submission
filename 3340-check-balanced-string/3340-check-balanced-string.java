class Solution {
    public boolean isBalanced(String num) {
        int so = 0;
        int se = 0;

        for(int i = 0; i < num.length(); i++){
            if(i%2 != 0){
                so += (int)(num.charAt(i) - '0');
            }else{
                se += (int)(num.charAt(i) - '0');
            }
        }

        return so == se;
    }
}