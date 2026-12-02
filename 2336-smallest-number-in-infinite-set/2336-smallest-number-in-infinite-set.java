class SmallestInfiniteSet {
    int arr[] ;
    int i ;
    public SmallestInfiniteSet() {
        arr = new int[1001];
        Arrays.fill(arr , 1);
        i = 1;
    }
    
    public int popSmallest() {
        int ans = i;
        arr[i] = 0;
        for(int x = i + 1 ; x < 1001 ; x++){
            if(arr[x] == 1){
                i = x;
                break;
            }
        }
        return ans;
    }
    
    public void addBack(int num) {
        if(arr[num] == 0){
            arr[num] = 1;
            if(num < i) i = num;
        }
    }
}

/**
 * Your SmallestInfiniteSet object will be instantiated and called as such:
 * SmallestInfiniteSet obj = new SmallestInfiniteSet();
 * int param_1 = obj.popSmallest();
 * obj.addBack(num);
 */