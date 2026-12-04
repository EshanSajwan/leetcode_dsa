class Trie {
    class Node{
        Node[] arr;
        boolean flag;
        Node(){
            this.arr = new Node[26];
            this.flag = false;
        }
    }
    Node root;
    public Trie() {
        root = new Node();
    }
    
    public void insert(String word) {
        put(root , 0 , word);
    }

    private void put(Node node , int i , String w){
        if(i == w.length()){
            node.flag = true;
            return;
        }
        int index = w.charAt(i) - 'a';
        if(node.arr[index] == null) node.arr[index] = new Node();
        put(node.arr[index] , i + 1 , w);
    }
    
    public boolean search(String word) {
        return find(root , 0 , word);
    }

    private boolean find(Node node , int i , String w){
        if(i == w.length()) return node.flag;
        int index = w.charAt(i) - 'a';
        if(node.arr[index] == null) return false;
        return find(node.arr[index] , i +1 , w);
    }
    
    public boolean startsWith(String prefix) {
        return isPresent(root , 0 , prefix);
    }

    private boolean isPresent(Node node , int i , String w){
        if(i == w.length()) return true;
        int index = w.charAt(i) - 'a';
        if(node.arr[index] == null) return false;
        return isPresent(node.arr
        [index] , i +1 , w);
    }
}

/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * boolean param_2 = obj.search(word);
 * boolean param_3 = obj.startsWith(prefix);
 */