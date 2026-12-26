class Solution {
    public String largestEven(String s) {
        int x = s.length()-1;
        while(true){
            if(x < 0){
                return "";
            }
            if((int)(s.charAt(x)-'0')%2 == 0){
                break;
            }
            x--;
        }
        
        return s.substring(0,x+1);

    }
}




