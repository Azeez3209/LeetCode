class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int rows= mat.length;
        int cols= mat[0].length;

        int [][]ans= new int[rows][cols];
        Queue <int[]> q= new LinkedList<>();

        for(int i=0; i<rows; i++){
            Arrays.fill(ans[i], -1);
        }

        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                if(mat[i][j] == 0){
                    ans[i][j] = 0;
                    q.add(new int[]{i,j});
                }
            }
        }
        int []dr= {-1, 1, 0, 0};
        int []dc= {0, 0, -1, 1};

        while(!q.isEmpty()){
            int []current=q.poll();

            int row= current[0];
            int col= current[1];

            for(int d=0; d<4; d++){

               int newRow= row + dr[d];
               int newCol= col + dc[d];
                
                if(newRow >= 0 && newCol >=0 && newRow < rows && newCol < cols && ans[newRow][newCol] == -1){
                    ans[newRow][newCol] = ans[row][col] + 1;
                    q.add(new int[]{newRow, newCol});
                }
            }
        }
        return ans;
    }
}