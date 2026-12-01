class Solution {
    List<List<Integer>> rooms;
    boolean unlocked[];
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n = rooms.size();
        unlocked = new boolean[n];
        this.rooms = rooms;
        dfs(0);
        for(boolean lock : unlocked)
        if(!lock) return false;
        return true;
    }
    private void dfs(int room){
        unlocked[room] = true;
        for(int key : rooms.get(room)){
            if(!unlocked[key]) dfs(key);
        }
    }
}