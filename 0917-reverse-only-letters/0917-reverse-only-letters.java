class Solution {
    public String reverseOnlyLetters(String s) {
        StringBuilder sb = new StringBuilder(s);
        int l = 0;
        int r = s.length()-1;

        while(l < r){
            if(Character.isLetter(s.charAt(l)) && Character.isLetter(s.charAt(r))){
                char temp = sb.charAt(l);
                sb.setCharAt(l, sb.charAt(r));
                sb.setCharAt(r, temp);
                r--;
                l++;
            }else if(!Character.isLetter(s.charAt(l)) && Character.isLetter(s.charAt(r))){
                l++;
            }else if(Character.isLetter(s.charAt(l)) && !Character.isLetter(s.charAt(r))){
                r--;
            }else{
                r--;
                l++;
            }
        }

        return sb.toString();
    }
}