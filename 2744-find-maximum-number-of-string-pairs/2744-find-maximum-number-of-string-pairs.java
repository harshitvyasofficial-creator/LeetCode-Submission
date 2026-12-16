class Solution {

    public String reverse(String s){
        String a = "";

        for(int i = 0; i < s.length(); i++){
            a += s.charAt(s.length()-i-1);
        }

        return a;
    }

    public int maximumNumberOfStringPairs(String[] words) {
        int c = 0;

        for(int i = 0; i < words.length-1; i++){
            for(int j = i+1; j < words.length; j++){
                if(words[i].equals(reverse(words[j]))){
                    c++;
                }
            }
        }

        return c;
    }
}