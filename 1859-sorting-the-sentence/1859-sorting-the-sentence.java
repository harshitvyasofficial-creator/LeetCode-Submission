class Solution {
    public String sortSentence(String s) {
        String a[] = s.split(" ");
        String b[] = new String[a.length];
        
        for(int i = 0; i < a.length; i++){
            b[a[i].charAt(a[i].length()-1) - '0'-1] = a[i].substring(0,a[i].length()-1);
        }

        String c = "";
        for(int i = 0; i < b.length; i++){
            c+= b[i];
            if(i != b.length-1) c+= " ";
        }

        return c;
    }
}