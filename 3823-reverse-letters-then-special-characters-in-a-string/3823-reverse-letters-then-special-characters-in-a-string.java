class Solution {
    public String reverseByType(String s) {
        StringBuilder sb = new StringBuilder(s);
        int x = 0;
        int y = sb.length()-1;
        String ans = "";

        while(x < y){
            if(!Character.isLetter(sb.charAt(x)) && !Character.isLetter(sb.charAt(y))){
                char temp = sb.charAt(x);
                sb.setCharAt(x, sb.charAt(y));
                sb.setCharAt(y, temp);
                y--;
                x++;
            }else if(Character.isLetter(sb.charAt(x)) && !Character.isLetter(sb.charAt(y))){
                x++;
            }else if(!Character.isLetter(sb.charAt(x)) && Character.isLetter(sb.charAt(y))){
                y--;
            }else{
                y--;
                x++;
            }
        }

        x = 0;
        y = sb.length()-1;
        
        while(x < y){
            if(Character.isLetter(sb.charAt(x)) && Character.isLetter(sb.charAt(y))){
                char temp = sb.charAt(x);
                sb.setCharAt(x, sb.charAt(y));
                sb.setCharAt(y, temp);
                y--;
                x++;
            }else if(!Character.isLetter(sb.charAt(x)) && Character.isLetter(sb.charAt(y))){
                x++;
            }else if(Character.isLetter(sb.charAt(x)) && !Character.isLetter(sb.charAt(y))){
                y--;
            }else{
                y--;
                x++;
            }
        }

        return sb.toString();
    }
}