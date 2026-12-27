class Solution {
    public boolean isValidSudoku(char[][] board) {
        int n = board.length;
        int c =-1;
        int r = -1;
        boolean empty=true;
        for(int i = 0;i<n;i++){
           for(int j=0;j<n;j++){
            if(board[i][j]=='.'){
                continue;
            }
            int number = board[i][j] - '0';
            r=i;
            c=j;
            if(issafe(board,r,c,number)){
                continue;
            }
            else{
                return false;
            }
           }
        }
        return true;
    }
     public boolean issafe(char[][] board,int r,int c,int num){
        for(int i = 0;i<board.length;i++){
            if(i!=c && board[r][i]==(char)(num + '0')){
                return false;
            }
        }
        for(int i = 0;i<board.length;i++){
            if(i!=r && board[i][c]==(char)(num + '0')){
                return false;
            }
        }
        int sq = (int)(Math.sqrt(board.length));
        int row = r - (r%sq);
        int col = c - (c%sq);
        for(int i=row;i<row+sq;i++){
            for(int j=col;j<col+sq;j++){
                if((i!=r || j!=c) && (board[i][j]==(char)(num + '0'))){
                    return false;
                }
            }
        }
        return true;
    }
}