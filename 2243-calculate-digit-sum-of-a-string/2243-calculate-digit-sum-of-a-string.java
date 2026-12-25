class Solution {
    public String digitSum(String s, int k) {
         while(s.length() > k) {
            String sy = "";
            for(int i = 0; i < s.length(); i += k) {
                String st = s.substring(i, Math.min(i+k, s.length()));
                int sum = 0;
                for(int j = 0; j < st.length(); j++) {
                    sum += st.charAt(j) - '0';
                }
                sy += sum;
            }
            s = sy;
        }

        return s;
    }
}