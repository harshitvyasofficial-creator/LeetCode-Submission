import java.math.BigInteger;

class Solution {
    public int getLucky(String s, int k) {
        String num = "";
        for(int i = 0; i < s.length(); i++){
            num += (int)(s.charAt(i) - 'a') + 1;
        }

        long n = 0;
        for(int i = 0; i < num.length(); i++){
            n += num.charAt(i) - '0';
        }
        
        for(int i = 1; i < k; i++){
            long x = 0;
            while(n > 0){
                x += n % 10;
                n /= 10;
            }
            n = x;
        }
        return (int)n;

    }
}