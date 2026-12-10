class Solution {
    public boolean isValid(String word) {
        if(word.length() < 3) return false;
        boolean[] valid = new boolean[256];
        for(char ch = 'a' ; ch <= 'z' ; ch++) valid[ch] = true;
        for(char ch = 'A' ; ch <= 'Z' ; ch++) valid[ch] = true;
        for(char ch = '0' ; ch <= '9' ; ch++) valid[ch] = true;
        boolean v = false , c = false;
        
        for(char ch : word.toCharArray()){
            if(!valid[ch]) return false;
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' || 
                ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') v = true;
            else if(!Character.isDigit(ch)) c = true;
        }
        return v && c;
    }
}