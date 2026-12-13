class Solution {
    public int balancedStringSplit(String s) {
        char c = s.charAt(0);
        int f = 0;
        int se = 0;
        int ans = 0; 
        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i) == c){
                f++;
            }else{
                se++;
            }

            if(f == se){
                ans++;
                se = 0;
                f = 0;
            } 
        }

        return ans;
    }
}