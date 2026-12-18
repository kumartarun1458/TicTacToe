public class ttt{
    public static boolean checkWinner(char[][] board){
        int n=board.length;
        for(int i=0;i<board.length;i++){
            int rowx=0;
            int rowo=0;
            int colx=0;
            int colo=0;
            for(int j=0;j<board.length;j++){
                if(board[i][j]=='x')
                    rowx++;
                if(board[i][j]=='o')
                    rowo++;
                if(board[j][i]=='x')
                    colx++;
                if(board[j][i]=='o')
                    colo++;
            }
            if(rowx==n||rowo==n||colx==n||colo==n){
                return true;
            }
        }
        int d1x=0,d1o=0,d2x=0,d2o=0;
            for(int i=0;i<board.length;i++){
                if(board[i][i]=='x')
                    d1x++;
                if(board[i][i]=='o')
                    d1o++;
                if(board[i][n-i-1]=='x')
                    d2x++;
                if(board[i][n-i-1]=='o')
                    d2o++;

            }
        
            if(d1x==n||d1o==n||d2x==n||d2o==n){
                return true;
            }
            return false;
    }
            

public static void main(String[] args){
    char[][] board={
        {'x','o','x','o'},
        {'o','x','o','o'},
        {'o','x','x','o'},
        {'o','o','x','o'}
    };
    System.out.println(checkWinner(board));
}
}