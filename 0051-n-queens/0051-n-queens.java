class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> list = new ArrayList<>();
        char[][] board = new char[n][n];
        for(int i = 0; i < n; i++){
            Arrays.fill(board[i], '.');
        }
        helper(board,0,list);
        return list;
    }
    public void helper(char[][] board, int row, List<List<String>> list){
        if(row == board.length){
            List<String> ans = new ArrayList<>();
            for(int i = 0; i < board.length; i++){
                 ans.add(new String(board[i]));
            }

           list.add(ans);
           return;
        }
        for(int i = 0;i<board.length;i++){
            if(issafe(board,row,i)){
                board[row][i]='Q';
                helper(board,row+1,list);
                board[row][i]='.';
            }
        }
    }
    public boolean issafe(char[][] board,int r,int c){
        for(int i =0;i<r;i++){
            if(board[i][c]=='Q'){
                return false;
            }
        }
        int left = Math.min(r,c);
        for(int i = 1;i<=left;i++){
            if(board[r-i][c-i]=='Q'){
                return false;
            }
        }
        int right = Math.min(r,board.length-c-1);
        for(int i=1;i<=right;i++){
            if(board[r-i][c+i]=='Q'){
                return false;
            }
        }
        return true;
    }
}