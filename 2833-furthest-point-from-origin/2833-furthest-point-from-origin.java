class Solution {
    public int furthestDistanceFromOrigin(String moves) {
        int dir = 0;
        int x = 0;

        for(int i = 0; i < moves.length(); i++){
            if(moves.charAt(i) == '_') x++;

            if(moves.charAt(i) == 'R')dir++;
            else if(moves.charAt(i) == 'L')dir--;
        }

        return x + Math.abs(dir);
    }
}