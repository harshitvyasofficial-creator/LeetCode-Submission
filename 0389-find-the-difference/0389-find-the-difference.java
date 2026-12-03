class Solution {
    public char findTheDifference(String s, String t) {
        StringBuilder sbs = new StringBuilder(s);
        StringBuilder sbt = new StringBuilder(t);

        for(int i = 0; i < sbs.length(); i++){
            for(int j = 0; j < sbt.length(); j++){
                if(sbs.charAt(i) == sbt.charAt(j)){
                    sbs.setCharAt(i, ' ');
                    sbt.setCharAt(j, ' ');
                }
            }
        }

        for(int i = 0; i < sbt.length(); i++){
            if(sbt.charAt(i) != ' '){
                return sbt.charAt(i);
            }
        }

        return ' ';
    }
}