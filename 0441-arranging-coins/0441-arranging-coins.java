class Solution {
    public int arrangeCoins(int n) {
        int c = 1;
        int count = 0;
        while(n>0){
            n -= c;
            if(n < 0){
                break;
            }
            count++;
            c++;
        }

        return count;
    }
}