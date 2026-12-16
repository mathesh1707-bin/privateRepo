//547

//Find components using bfs 
class Solution {
    static void bfs(boolean[]visited,int node,int [][]adj){
        Queue<Integer> q=new LinkedList<>();
        visited[node]=true;
        q.offer(node);
        while(!q.isEmpty()){
            int x=q.poll();
            for(int i=0;i<adj.length;i++){
                if(adj[x][i]==1 && !visited[i]){
                    visited[i]=true;
                    q.offer(i);
                }
            }
        }
    }
    public int findCircleNum(int[][] adj) {
        boolean [] visited=new boolean[adj.length];
        int count=0;
        for(int i=0;i<adj.length;i++){
            if(!visited[i]){
                count++;
                bfs(visited,i,adj);
            }
        }
        return count;
    }
}
