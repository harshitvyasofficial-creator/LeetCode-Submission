class Solution {
    public String makeGood(String s) {
        String ans = "";
        Stack<Character> st = new Stack<>();
        for(int i = 0; i < s.length(); i++){
            if(!st.isEmpty() && (Character.isUpperCase(s.charAt(i)) && Character.isLowerCase(st.peek()) && s.charAt(i) == Character.toUpperCase(st.peek()) || Character.isUpperCase(st.peek()) && Character.isLowerCase(s.charAt(i))&& s.charAt(i) == Character.toLowerCase(st.peek()))){
                st.pop();
            }else{
                st.push(s.charAt(i));
            }
        }

        while(!st.isEmpty()){
            ans = st.pop() + ans;
        }
        return ans;
    }
}