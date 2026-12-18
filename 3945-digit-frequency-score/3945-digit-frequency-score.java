class Solution {
    public int digitFrequencyScore(int n) {
        int temp=0;
        int sum=0;
        while(n>0){
            temp=n%10;
            sum+=temp;
            n=n/10;
        }
        return sum;
    }
}