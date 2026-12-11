class Solution {
    public boolean backspaceCompare(String s, String t) {
        Stack<Character> sts = new Stack<>();
        Stack<Character> stt = new Stack<>();

        for(int i = 0; i < s.length(); i++){
            if(!sts.isEmpty() && s.charAt(i) == '#'){
                sts.pop();
            }else if(s.charAt(i) != '#'){
                sts.push(s.charAt(i));
            }
        }

        for(int i = 0; i < t.length(); i++){
            if(!stt.isEmpty() && t.charAt(i) == '#'){
                stt.pop();
            }else if(t.charAt(i) != '#'){
                stt.push(t.charAt(i));
            }
        }

        if(sts.size() != stt.size()) return false;

        while(!sts.isEmpty()){
            if(sts.pop() != stt.pop()) return false;
        }
        return true;
        
    }
}