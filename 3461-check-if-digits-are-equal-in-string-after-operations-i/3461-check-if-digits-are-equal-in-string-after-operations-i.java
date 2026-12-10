class Solution {
    public boolean hasSameDigits(String s) {
        StringBuilder sb = new StringBuilder(s) ;
        while(sb.length() > 2){
            for(int i = 0 ; i < sb.length() - 1 ; i++){
                sb.setCharAt(i , (char) ((((sb.charAt(i) - '0') + (sb.charAt(i + 1) - '0')) % 10 ) + '0' ) );
            }
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.charAt(0) == sb.charAt(1);
    }
}