class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        char[] j = new char[jewels.length()];
        char[] s = new char[stones.length()];

        for(int i = 0; i < jewels.length(); i++){
            j[i] = jewels.charAt(i);
        }


        for(int i = 0; i < stones.length(); i++){
            s[i] = stones.charAt(i);
        }

        int count = 0;
        for(int i = 0; i < j.length; i++){
            for(int k = 0; k < s.length; k++){
                if(j[i] == s[k]){
                    count++;
                }
            }
        }

        return count;
    }
}