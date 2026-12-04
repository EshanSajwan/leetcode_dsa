class Solution {
    List<String> al;
    String[] num;
    public List<String> letterCombinations(String digits) {
        num = new String[10];
        num[2] = "abc";
        num[3] = "def";
        num[4] = "ghi";
        num[5] = "jkl";
        num[6] = "mno";
        num[7] = "pqrs";
        num[8] = "tuv";
        num[9] = "wxyz";
        al = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        build(0 , digits , sb);
        return al;
    }
    private void build(int i , String dig , StringBuilder sb){
        String s = num[dig.charAt(i) - '0'];
        for(char ch : s.toCharArray()){
            sb.append(ch);
            if(i == dig.length() - 1) al.add(sb.toString());
            else build(i + 1 , dig , sb);
            sb.deleteCharAt(sb.length() - 1);
        }
    }
}