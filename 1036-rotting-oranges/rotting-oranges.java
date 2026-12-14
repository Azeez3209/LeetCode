class Solution {
    public int orangesRotting(int[][] grid) {
        int rows= grid.length;
        int cols= grid[0].length;

        Queue<int []> q= new LinkedList<>();
        int minutes= 0;
        int fresh= 0;

        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                if(grid[i][j] == 2){
                    q.add(new int[]{i,j});
                }
                else if(grid[i][j] == 1){
                    fresh++;
                }
            }
        }

        int []dr = {-1,1,0,0};
        int []dc = {0,0,-1,1};

        while(!q.isEmpty() && fresh > 0){
            int size= q.size();

            for(int i=0; i<size; i++){
                int []current= q.poll();

                int row= current[0];
                int col= current[1];

                for(int d=0; d<4; d++){

                    int newRow= row + dr[d];
                    int newCol= col + dc[d];

                    if(newRow >= 0 && newCol >= 0 && newRow < rows && newCol < cols && grid[newRow][newCol] == 1) {

                        grid[newRow][newCol] = 2;
                        q.add(new int[]{newRow, newCol});
                        fresh--;
                    }
                }
            }
         minutes++;
        }
        return fresh == 0? minutes : -1;
    }
}