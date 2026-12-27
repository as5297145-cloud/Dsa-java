class Solution {
    public void solveSudoku(char[][] board) {
       solve(board);
    }
    public boolean solve(char[][] board){
        int n = board.length;
        int c =-1;
        int r = -1;
        boolean empty=true;
        for(int i = 0;i<n;i++){
           for(int j=0;j<n;j++){
            if(board[i][j]=='.'){
                r=i;
                c=j;
                empty=false;
                break;
            }
           }
           if(empty==false){
            break;
           }
        }
        if(empty==true){
            return true;
        }
        for(int number=1;number<=n;number++){
            if(issafe(board,r,c,number)){
                board[r][c]=(char)(number + '0');
                if(solve(board)){
                    return true;
                }
                else{
                    board[r][c]='.';
                }
            }
        }
        return false;
    }
    public boolean issafe(char[][] board,int r,int c,int num){
        for(int i = 0;i<board.length;i++){
            if(board[r][i]==(char)(num + '0')){
                return false;
            }
        }
        for(int i = 0;i<board.length;i++){
            if(board[i][c]==(char)(num + '0')){
                return false;
            }
        }
        int sq = (int)(Math.sqrt(board.length));
        int row = r - (r%sq);
        int col = c - (c%sq);
        for(int i=row;i<row+sq;i++){
            for(int j=col;j<col+sq;j++){
                if(board[i][j]==(char)(num + '0')){
                    return false;
                }
            }
        }
        return true;
    }
}