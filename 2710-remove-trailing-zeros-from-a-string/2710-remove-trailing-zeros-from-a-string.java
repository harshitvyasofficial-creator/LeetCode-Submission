class Solution {
    public String removeTrailingZeros(String num) {
        StringBuilder sb = new StringBuilder(num);
        int x = num.length()-1;
        while(true){
            if(num.charAt(x) != '0'){
                break;
            }
            sb.deleteCharAt(x);
            x--;

        }
        return sb.toString();
    }
}