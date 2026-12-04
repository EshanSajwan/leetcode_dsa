class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> stack = new Stack<>();
        int nextWarmer[] = new int[temperatures.length];
        for(int i = temperatures.length - 1; i > -1 ; i--){
            while(!stack.isEmpty() && 
                temperatures[stack.peek()] <= temperatures[i])
            {
                stack.pop();
            }
            if(stack.isEmpty()) nextWarmer[i] = 0;
            else nextWarmer[i] = stack.peek() - i;
            stack.push(i);
        }
        return nextWarmer;
    }
}