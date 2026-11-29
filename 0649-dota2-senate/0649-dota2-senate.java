class Solution {
    public String predictPartyVictory(String senate) {
        Queue<Integer> R = new LinkedList<>() , 
                D = new LinkedList<>();
        int i = 0;
        for(; i < senate.length() ; i++){
            if(senate.charAt(i) == 'R') R.offer(i);
            else D.offer(i);
        }
        while(!R.isEmpty() && !D.isEmpty()){
            if(R.peek() < D.peek()){
                D.poll();
                R.poll();
                R.offer(i++);
            } else {
                D.poll();
                R.poll();
                D.offer(i++);
            }
        }
        if(R.isEmpty()) return "Dire";
        return "Radiant";
    }
}