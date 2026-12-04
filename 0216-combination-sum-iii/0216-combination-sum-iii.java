class Solution {
    List<List<Integer>> al;
    public List<List<Integer>> combinationSum3(int k, int n) {
        al = new ArrayList<>();
        build(k , n , new ArrayList<>() , 0);
        return al;
    }
    private void build(int k , int sum , List<Integer> l , int last){
        if(k == 0){
            if(sum == 0){
                al.add(new ArrayList<>(l));
            }
            return;
        }
        if(sum < 0) return;
        for(int i = last + 1 ; i < 10 ; i++){
            if(sum >= i){
                l.add(i);
                build(k - 1 , sum - i , l , i);
                l.removeLast();
            }
        }
    }
}