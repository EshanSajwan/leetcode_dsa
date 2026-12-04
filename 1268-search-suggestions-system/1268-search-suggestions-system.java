class Solution {
    class Trie{
        Trie[] arr;
        boolean flag;
        Trie(){
            this.arr = new Trie[26];
            this.flag = false;
        }
    }
    public List<List<String>> suggestedProducts(String[] products, String searchWord) {
        List<List<String>> ans = new ArrayList<>();
        Trie root = new Trie();

        for(String s : products) {
            Trie node = root;
            for(char ch : s.toCharArray()){
                int index = ch - 'a';
                if(node.arr[index] == null) node.arr[index] = new Trie();
                node = node.arr[index];
            }
            node.flag = true;
        }
        Trie from = root;
        StringBuilder sb = new StringBuilder();
        for(char ch : searchWord.toCharArray()){
            int index = ch -'a';
            if(from != null) from = from.arr[index];
            sb.append(ch);
            List<String> al = new ArrayList<>();
            if(from != null) findWith(from , sb , al);
            ans.add(al);
        }
        return ans;
    }
    private void findWith(Trie node , StringBuilder sb , List<String> al){
        if(node.flag) al.add(sb.toString());
        for(int i = 0 ; i < 26 ; i++){
            if(al.size() == 3) break;
            if(node.arr[i] != null){
                sb.append((char)(i + 'a'));
                findWith(node.arr[i] , sb , al);
                sb.deleteCharAt(sb.length() - 1);
            }
        }
    }
}