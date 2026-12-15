class Solution {
    public String shortestPalindrome(String s) {
        int i = 0 , j = s.length() - 1;
        while(j > -1){
            if(s.charAt(i) == s.charAt(j)) i++;
            j--;
        }
        if(i == s.length()) return s;
        String x = s.substring(i);
        return new StringBuilder(x).reverse().toString() +
                                shortestPalindrome(s.substring(0 , i)) +
                                            x;
    }
}