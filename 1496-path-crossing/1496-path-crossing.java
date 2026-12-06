class Solution {
    record pair(int i , int j){}
    public boolean isPathCrossing(String path) {
        Map<pair , Boolean> map = new HashMap<>();
        int i = 0 , j = 0;
        map.put(new pair(i , j) , true);
        for(char ch : path.toCharArray()){
            if(ch == 'N') i--;
            else if(ch == 'E') j++;
            else if(ch == 'W') j--;
            else i++;
            if(map.containsKey(new pair(i , j))) return true;
            map.put(new pair(i , j) , true);
        }
        return false;
    }
}