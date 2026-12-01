class Solution {
    private void dfs(int curr , int[][] graph , int[] state){
        state[curr] = 1;
        for(int v : graph[curr]){
            if(state[v] == 0) {
                dfs(v,graph,state);
            }else if(state[v] == 1){
                state[curr] = 3;
                return;
            }
            
            if(state[v] == 3){
                state[curr] = 3;
            }
        }
        if(state[curr] == 1) state[curr] = 2;
    }

    public List<Integer> eventualSafeNodes(int[][] graph) {

        int[] state = new int[graph.length];
        for(int i = 0; i < graph.length ; i++){
            if(state[i] == 0){
                dfs(i,graph,state);
            }
        }
        List<Integer> ans = new ArrayList<>();
        for(int i = 0 ; i < state.length ; i++){
            if(state[i] == 2) ans.add(i);
        }
        return ans;
    }
}