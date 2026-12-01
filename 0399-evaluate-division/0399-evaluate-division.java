class Solution {
    record Node(String s , double val){}
    Map<String , List<Node>> adj ;
    public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
        adj = new HashMap<>();
        int n = equations.size();
        for(int i = 0 ; i < n ; i++){
            String x = equations.get(i).get(0) , y = equations.get(i).get(1);
            // {x , y} -> value
            // {y , x} -> 1/value
            adj.putIfAbsent(x , new ArrayList<>());
            adj.get(x).add(new Node(y , values[i]));
            adj.putIfAbsent(y , new ArrayList<>());
            adj.get(y).add(new Node(x , 1.0 / values[i]));
        }
        double ans[] = new double[queries.size()];
        for(int i = 0 ; i < queries.size() ; i++){
            String x = queries.get(i).get(0) , y = queries.get(i).get(1);
            if(!adj.containsKey(x) || !adj.containsKey(y)){
                ans[i] = -1.0;
            }
            else ans[i] = dfs(x , y , new HashSet<>());
        }
        return ans;
    }
    private double dfs(String x , String y , Set<String> seen){
        if(x.equals(y)) return 1.0;
        seen.add(x);
        for(Node vx : adj.get(x)){
            if(!seen.contains(vx.s)){
                double result = dfs(vx.s , y , seen);
                if(result != -1.0) return vx.val * result;
            }
        }
        return -1.0;
    }
}