class Solution {
    public int strStr(String a, String b) {
        if(b.length() == 0) return 0;
        if(a.equals(b)) return 0;
        for(int i = 0; i <= a.length()-b.length(); i++){
            if(a.substring(i, i+b.length()).equals(b)) return i;
        }
        return -1;
    }
}