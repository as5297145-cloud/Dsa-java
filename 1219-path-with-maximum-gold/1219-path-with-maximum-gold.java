class Solution {
    public int getMaximumGold(int[][] grid) {
        boolean[][] v = new boolean[grid.length][grid[0].length];
        int ans = 0;
        int gold = 0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                gold = Math.max(helper(grid,i,j,v),gold);
            }
        }
        return gold;
    }
    public int helper(int[][] grid,int r,int c,boolean[][] v ){
        if(c>=grid[0].length || r>=grid.length || c<0 || r<0 || grid[r][c]==0 || v[r][c]){
            v[r][c]=true;
            return 0;
        }
        int up = 0;
        int down = 0;
        int left = 0;
        int right = 0;
        v[r][c]=true;
        if(r>0){
            up=helper(grid,r-1,c,v);
        }
        if(c>0){
            left=helper(grid,r,c-1,v);
        }
        if(r<grid.length-1){
            down=helper(grid,r+1,c,v);
        }
        if(c<grid[0].length-1){
            right=helper(grid,r,c+1,v);
        }
        v[r][c]=false;
        return grid[r][c] + Math.max(Math.max(up,down),Math.max(left,right));
    }
}