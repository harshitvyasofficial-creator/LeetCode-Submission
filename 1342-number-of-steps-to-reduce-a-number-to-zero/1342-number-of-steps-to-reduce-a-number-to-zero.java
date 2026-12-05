class Solution {
    public int numberOfSteps(int num) {
        return h(num);
    }

    public static int h(int n){
        if(n == 0){
            return 0;
        }

        if(n%2 == 0){
            return 1 + h(n/2);
        }

        return 1 + h(n-1);
    }
}