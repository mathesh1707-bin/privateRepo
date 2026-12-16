//200.
class Solution {

    static void bfs(char[][] grid,boolean[][]visited,int i,int j){
        int [] dr={-1,1,0,0};
        int [] dc={0,0,-1,1};
        Queue<int []> q=new LinkedList<>();
        q.offer(new int[]{i,j});
        visited[i][j]=true;

        while(!q.isEmpty()){
            int []cell=q.poll();
            int r=cell[0];
            int c=cell[1];
            for(int k=0;k<4;k++){
                int nr=r+dr[k];
                int nc=c+dc[k];
                if(nr<0 ||nc<0 || nr>=grid.length || nc>=grid[0].length){
                    continue;
                }
                if(!visited[nr][nc] && grid[nr][nc]=='1'){
                    q.offer(new int[]{nr,nc});
                    visited[nr][nc]=true;
                }
            }
        }
        
    }
    public int numIslands(char[][] grid) {
        int row=grid.length;
        int col=grid[0].length;

        boolean [][] visited= new boolean[row][col];
        int count=0;
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                if(!visited[i][j] && grid[i][j]!='0'){
                    count++;
                    bfs(grid,visited,i,j);
                }
            }
        }
        return count;
    }
}
