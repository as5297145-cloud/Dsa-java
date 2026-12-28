class Solution {
    public boolean exist(char[][] board, String word){
        boolean[][] visited = new boolean[board.length][board[0].length];
        for(int i = 0; i < board.length; i++){
            for(int j = 0; j < board[0].length; j++){
                if(helper(board, i, j, word, 0, visited)){
                    return true;
                }
            }
        }
        return false;
    }
    public boolean helper(char[][] board,int r,int c,String word,int index,boolean[][] visited){
        if (r < 0 || c < 0 || r >= board.length ||
             c >= board[0].length || visited[r][c] ||
            board[r][c] != word.charAt(index)) {
             return false;
        }
        if(index==word.length()-1){
            return true;
        }
        visited[r][c] = true;
        index++;
        if(r<board.length-1){
            if(helper(board,r+1,c,word,index,visited)){
                visited[r][c] = false;
                return true;
            }
        }
        if(c<board[0].length-1){
            if(helper(board,r,c+1,word,index,visited)){
                visited[r][c] = false;
                return true;
            }
        }
        if(r>0){
            if(helper(board,r-1,c,word,index,visited)){
                visited[r][c] = false;
                return true;
            }
        }
        if(c>0){
            if(helper(board,r,c-1,word,index,visited)){
                visited[r][c] = false;
                return true;
            }
        }
        visited[r][c]=false;
        return false;
    }
}