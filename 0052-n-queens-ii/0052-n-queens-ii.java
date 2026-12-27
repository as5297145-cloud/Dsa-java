class Solution {
    public int totalNQueens(int n) {
        boolean[][] board = new boolean[n][n];
        return queens(board,0);
    }
    public int queens(boolean[][] board,int r){
        if(r==board.length){
            return 1;
        }
        int c = 0;
        for(int i =0;i<board.length;i++){
            if(issafe(board,r,i)){
                board[r][i]=true;
                c+=queens(board,r+1);
                board[r][i]=false;
            }
        }
        return c;
    }
    public boolean issafe(boolean[][] board,int r,int c){
        for(int i = 0;i<r;i++){
            if(board[i][c]){
                return false;
            }
        }
        int left= Math.min(r,c);
        for(int i =1;i<=left;i++){
            if(board[r-i][c-i]){
                return false;
            }
        }
        int right = Math.min(r,board.length-c-1);
        for(int i = 1;i<=right;i++){
            if(board[r-i][c+i]){
                return false;
            }
        }
        return true;
    }
}