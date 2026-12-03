class Solution {
    public String reverseWords(String s) {
        int left=0;
        int right=0;
        String result="";

        int index=0;
        while(index<s.length()){
            if(s.charAt(index)==' '){
                result+=s.charAt(index);
                index++;
                continue;
            }
            left=index;
            while(index<s.length() &&  s.charAt(index)!=' '){
                index++;
            }
            right=index-1;
            String add="";

            for( int i=left; i<=right; i++){
                add = s.charAt(i)+add;
            }
            result = result +  add;
        }
        return result;
        
    }
}